package co.com.datacom.config;

import co.com.datacom.domain.models.gateway.EmailGateway;
import co.com.datacom.domain.models.supplyplan.gateway.SupplyPlanRepository;
import co.com.datacom.domain.models.supplyorder.gateway.SupplyOrderRepository;
import co.com.datacom.domain.models.user.gateway.UserRepository;
import co.com.datacom.domain.usecase.project.SearchProjectUseCase;
import co.com.datacom.domain.usecase.supplyorder.ApproveSupplyOrderUseCase;
import co.com.datacom.domain.usecase.supplyorder.AssignSupplyOrderUseCase;
import co.com.datacom.domain.usecase.supplyorder.ManageSupplyOrderUseCase;
import co.com.datacom.domain.usecase.supplyorder.GetApprovalLevelsUseCase;
import co.com.datacom.domain.usecase.supplyorder.GetSupplyOrdersByOwnerUseCase;
import co.com.datacom.domain.usecase.supplyorder.GetSupplyOrdersForApprovalUseCase;
import co.com.datacom.domain.usecase.supplyorder.GetUserApproversUseCase;
import co.com.datacom.domain.usecase.supplyorder.RejectSupplyOrderUseCase;
import co.com.datacom.domain.usecase.supplyorder.RejectAssignedSupplyOrderUseCase;
import co.com.datacom.domain.usecase.supplyorder.UpdateSupplierForSupplyOrderUseCase;
import co.com.datacom.domain.usecase.supplyorder.MarkOrderReceivedUseCase;
import co.com.datacom.domain.usecase.supplyorder.RecordSatisfactionReceiptUseCase;
import co.com.datacom.domain.usecase.supplyorder.UpdateSupplyOrderUseCase;
import co.com.datacom.domain.usecase.supplyorder.GetSupplyOrderByIdUseCase;
import co.com.datacom.domain.usecase.supplyorder.GetFullyApprovedSupplyOrdersUseCase;
import co.com.datacom.domain.usecase.supplyplan.*;
import co.com.datacom.domain.usecase.user.GetAllUsersUseCase;
import co.com.datacom.infrastructure.drivenAdapter.jpa.users.UserApproverDataRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCaseConfig {

    @Bean
    public ManageSupplyOrderUseCase manageSupplyOrderUseCase(
            SupplyOrderRepository supplyOrderRepository,
            SupplyPlanRepository supplyPlanRepository,
            EmailGateway emailGateway,
            org.springframework.core.env.Environment env) {
        String approvalUrlTemplate = env.getProperty("datacom.approval-url-template", "");
        return new ManageSupplyOrderUseCase(supplyOrderRepository, supplyPlanRepository, emailGateway,
                approvalUrlTemplate);
    }

    // Alias para mantener compatibilidad con tests existentes
    @Bean(name = "createSupplyOrderUseCase")
    public ManageSupplyOrderUseCase createSupplyOrderUseCase(
            SupplyOrderRepository supplyOrderRepository,
            SupplyPlanRepository supplyPlanRepository,
            EmailGateway emailGateway,
            org.springframework.core.env.Environment env) {
        String approvalUrlTemplate = env.getProperty("datacom.approval-url-template", "");
        return new ManageSupplyOrderUseCase(supplyOrderRepository, supplyPlanRepository, emailGateway,
                approvalUrlTemplate);
    }

    @Bean
    public GetSupplyOrdersByOwnerUseCase getSupplyOrdersByOwnerUseCase(
            SupplyOrderRepository supplyOrderRepository) {
        return new GetSupplyOrdersByOwnerUseCase(supplyOrderRepository);
    }

    @Bean
    public GetSupplyOrdersForApprovalUseCase getSupplyOrdersForApprovalUseCase(
            SupplyOrderRepository supplyOrderRepository) {
        return new GetSupplyOrdersForApprovalUseCase(supplyOrderRepository);
    }

    @Bean
    public SearchProjectUseCase searchProjectUseCase(
            co.com.datacom.domain.models.project.gateway.ProjectRepository projectRepository) {
        return new SearchProjectUseCase(projectRepository);
    }

    @Bean
    public GetAllUsersUseCase getAllUsersUseCase(
            UserRepository userRepository) {
        return new GetAllUsersUseCase(userRepository);
    }

    @Bean
    public ApproveSupplyOrderUseCase approveSupplyOrderUseCase(
            SupplyOrderRepository supplyOrderRepository) {
        return new ApproveSupplyOrderUseCase(supplyOrderRepository);
    }

    @Bean
    public RejectSupplyOrderUseCase rejectSupplyOrderUseCase(
            SupplyOrderRepository supplyOrderRepository) {
        return new RejectSupplyOrderUseCase(supplyOrderRepository);
    }

    @Bean
    public GetApprovalLevelsUseCase getApprovalLevelsUseCase() {
        return new GetApprovalLevelsUseCase();
    }

    @Bean
    public UpdateSupplyOrderUseCase updateSupplyOrderUseCase(
            SupplyOrderRepository supplyOrderRepository,
            SupplyPlanRepository supplyPlanRepository,
            EmailGateway emailGateway) {
        return new UpdateSupplyOrderUseCase(supplyOrderRepository, supplyPlanRepository, emailGateway);
    }

    @Bean
    public GetSupplyOrderByIdUseCase getSupplyOrderByIdUseCase(
            SupplyOrderRepository supplyOrderRepository) {
        return new GetSupplyOrderByIdUseCase(supplyOrderRepository);
    }

    @Bean
    public GetFullyApprovedSupplyOrdersUseCase getFullyApprovedSupplyOrdersUseCase(
            SupplyOrderRepository supplyOrderRepository) {
        return new GetFullyApprovedSupplyOrdersUseCase(supplyOrderRepository);
    }

    @Bean
    public GetUserApproversUseCase getUserApproversUseCase(
            UserApproverDataRepository userApproverDataRepository) {
        return new GetUserApproversUseCase(userApproverDataRepository);
    }

    // ================ SupplyPlan Use Cases ================

    @Bean
    public CreateSupplyPlanUseCase createSupplyPlanUseCase(
            SupplyPlanRepository supplyPlanRepository) {
        return new CreateSupplyPlanUseCase(supplyPlanRepository);
    }

    @Bean
    public GetSupplyPlansUseCase getSupplyPlansUseCase(
            SupplyPlanRepository supplyPlanRepository) {
        return new GetSupplyPlansUseCase(supplyPlanRepository);
    }

    @Bean
    public UpdateSupplyPlanUseCase updateSupplyPlanUseCase(
            SupplyPlanRepository supplyPlanRepository) {
        return new UpdateSupplyPlanUseCase(supplyPlanRepository);
    }

    @Bean
    public DeleteSupplyPlanUseCase deleteSupplyPlanUseCase(
            SupplyPlanRepository supplyPlanRepository) {
        return new DeleteSupplyPlanUseCase(supplyPlanRepository);
    }

    @Bean
    public ManageSupplyPlanItemsUseCase manageSupplyPlanItemsUseCase(
            SupplyPlanRepository supplyPlanRepository) {
        return new ManageSupplyPlanItemsUseCase(supplyPlanRepository);
    }

    @Bean
    public LinkSupplyOrderToPlanUseCase linkSupplyOrderToPlanUseCase(
            SupplyPlanRepository supplyPlanRepository) {
        return new LinkSupplyOrderToPlanUseCase(supplyPlanRepository);
    }

    // ===== nuevos casos de uso de abastecimiento
    @Bean
    public AssignSupplyOrderUseCase assignSupplyOrderUseCase(SupplyOrderRepository supplyOrderRepository) {
        return new AssignSupplyOrderUseCase(supplyOrderRepository);
    }

    @Bean
    public RejectAssignedSupplyOrderUseCase rejectAssignedSupplyOrderUseCase(
            SupplyOrderRepository supplyOrderRepository) {
        return new RejectAssignedSupplyOrderUseCase(supplyOrderRepository);
    }

    @Bean
    public UpdateSupplierForSupplyOrderUseCase updateSupplierForSupplyOrderUseCase(
            SupplyOrderRepository supplyOrderRepository) {
        return new UpdateSupplierForSupplyOrderUseCase(supplyOrderRepository);
    }

    @Bean
    public MarkOrderReceivedUseCase markOrderReceivedUseCase(SupplyOrderRepository supplyOrderRepository) {
        return new MarkOrderReceivedUseCase(supplyOrderRepository);
    }

    @Bean
    public RecordSatisfactionReceiptUseCase recordSatisfactionReceiptUseCase(
            SupplyOrderRepository supplyOrderRepository) {
        return new RecordSatisfactionReceiptUseCase(supplyOrderRepository);
    }

}
