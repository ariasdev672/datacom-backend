package co.com.datacom.domain.usecase.supplyorder;

import co.com.datacom.domain.models.gateway.EmailGateway;
import co.com.datacom.domain.models.project.Project;
import co.com.datacom.domain.models.project.gateway.ProjectRepository;
import co.com.datacom.domain.models.shared.exceptions.BusinessException;
import co.com.datacom.domain.models.supplyorder.SupplyOrder;
import co.com.datacom.domain.models.supplyorder.SupplyOrderFactory;
import co.com.datacom.domain.models.supplyorder.SupplyOrderOperation;
import co.com.datacom.domain.models.supplyorder.SupplyOrderProject;
import co.com.datacom.domain.models.supplyorder.gateway.SupplyOrderRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Optional;


@RequiredArgsConstructor
public class CreateSupplyOrderUseCase {
    private static final Logger log = LoggerFactory.getLogger(CreateSupplyOrderUseCase.class);
    private final SupplyOrderRepository repository;
    private final ProjectRepository projectRepository;
    private final EmailGateway emailGateway;

    public void create(SupplyOrder supplyOrder){
        log.info("Validando solicitud de abastecimiento");
        SupplyOrder order = SupplyOrderFactory.create(supplyOrder);
        validateOrder(order);
        repository.createSupplyOrder(order);
        log.info("Orden de suministro creada con éxito: {}", supplyOrder.getId());
        sendMessage(supplyOrder);
        log.info("Email enviado a los aprobadores");
    }

    private void validateOrder(SupplyOrder order){
        List<SupplyOrderProject> projects = order.getProjects();
        BigDecimal orderTotal = SupplyOrderOperation.calculateOrderTotal().apply(order);
        if(!isProjectPercentValid(projects)){
            log.info("La suma de los porcentajes de los proyectos debe ser exactamente 100%. Orden: {}", order.getId());
            throw BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build();
        }
        boolean isProjectValid = projects.stream().anyMatch(project -> {
            try {
                return isValidProject(project, orderTotal, order.getShippingAddress().getDeliveryDate());
            } catch (ParseException e) {
                e.printStackTrace();
                return false;
            }
        });
        if(!isProjectValid){
            throw BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build();
        }
        log.info("Orden validada correctamente!.");
    }

    private boolean isValidProject(SupplyOrderProject supplyOrderProject, BigDecimal orderTotal, Calendar deliveryDate) throws ParseException {

        Optional<Project> projectOpt = projectRepository.findById(supplyOrderProject.getProjectId());
        
        if(projectOpt.isEmpty()){
            log.warn("El proyecto {} no existe.", supplyOrderProject.getProjectId());
            return false;
        }
        Project project = projectOpt.get();
        BigDecimal projectAmount = project.getAmount();
        BigDecimal amount = orderTotal.multiply(BigDecimal.valueOf(supplyOrderProject.getPercentage()))
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);

        if (amount.compareTo(projectAmount) > 0) {
            log.warn("Fondos insuficientes en el proyecto {} para cubrir el costo de la orden.", project.getTitle());
            return false;
        }

        if(deliveryDate.before(project.getStartAt()) || deliveryDate.after(project.getEndAt())){
            log.warn("El proyecto {} no está disponible en la fecha de entrega de la orden.", project.getTitle());
            return false;
        }

        return true;
    }

    private boolean isProjectPercentValid(List<SupplyOrderProject> projects){
        double totalPercent = projects.stream().map(project -> project.getPercentage())
                .reduce(0.0, (acumulador, porcentaje) -> acumulador + porcentaje);
        return totalPercent == 100;
    }

    private void sendMessage(SupplyOrder supplyOrder){
        List<String> emailApprovals = new ArrayList<>();
        supplyOrder.getApprovers().forEach(approver -> {
            emailApprovals.add(approver.getEmail());
        });
        String message = "el usuario: "+ supplyOrder.getOwnerUserId() + " te ha agregado como aprobador en la Solicitud de Abastecimiento: "
                + supplyOrder.getDescription() + ", ingresa al sistema para aprobarla o para solicitar más información.";
        emailGateway.sendEmail(emailApprovals, "Solicitud de Abastecimiento No. "+supplyOrder.getId(), message);
    }
}
