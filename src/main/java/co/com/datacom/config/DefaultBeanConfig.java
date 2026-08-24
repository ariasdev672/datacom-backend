package co.com.datacom.config;

import co.com.datacom.domain.models.gateway.EmailGateway;
import co.com.datacom.domain.models.project.Project;
import co.com.datacom.domain.models.project.gateway.ProjectRepository;
import co.com.datacom.domain.models.purchaseorder.PurchaseOrderStatus;
import co.com.datacom.domain.models.shared.SupplierInfo;
import co.com.datacom.domain.models.supplyorder.SupplyOrder;
import co.com.datacom.domain.models.purchaseorder.PurchaseOrder;
import co.com.datacom.domain.models.purchaseorder.gateway.PurchaseOrderRepository;
import co.com.datacom.domain.models.supplyorder.gateway.SupplyOrderRepository;
import lombok.extern.java.Log;
import co.com.datacom.domain.models.audit.gateway.AuditLogGateway;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.logging.Level;

/*
 * Contiene definiciones de beans usados por defecto cuando no se han encontrado alternativas de implementación.
 * Se usa para facilitar la demostración de capacidades agregadas gradualmente mediante los diferentes driven-adapters
 */
@Log
@Configuration
public class DefaultBeanConfig {
    @Bean
    @ConditionalOnMissingBean
    public EmailGateway emailGateway() {
        alertFakeBean("EmailGateway");
        return emailGateway;
    }

    @Bean
    @ConditionalOnMissingBean
    @Profile("fake")
    public SupplyOrderRepository supplyOrderRepository() {
        alertFakeBean("SupplyOrderRepository");
        return supplyOrderRepository;
    }

    @Bean
    @ConditionalOnMissingBean
    public ProjectRepository projectRepository() {
        alertFakeBean("ProjectRepository");
        return projectRepository;
    }

    private void alertFakeBean(String beanName) {
        log.log(Level.WARNING, "CONFIGURACION FAKE: " + beanName, beanName);
    }

    private final ProjectRepository projectRepository = new ProjectRepository() {
        @Override
        public Optional<Project> findById(String id) {
            log.info("Usando ProjectRepository.findById sin implementación");
            return Optional.empty();
        }

        @Override
        public List<Project> findAll() {
            log.info("Usando ProjectRepository.findAll sin implementación");
            return List.of();
        }
    };

    private final EmailGateway emailGateway = new EmailGateway() {
        @Override
        public void sendEmail(List<String> to, String subject, String messageBody) {
            log.info("Usando EmailGateway.sendEmail sin implementación");
        }
    };

    private final SupplyOrderRepository supplyOrderRepository = new SupplyOrderRepository() {
        @Override
        public void cancelSupplyOrder(String orderId, String owner) {
            log.info("Usando SupplyOrderRepository.cancelSupplyOrder sin implementación");
        }

        @Override
        public void reactivateForApprover(String orderId, String approverId, Date reactivatedAt) {
            log.info("Usando SupplyOrderRepository.reactivateForApprover sin implementación");
        }

        @Override
        public void createSupplyOrder(SupplyOrder supplyOrder) {
            log.info("Usando SupplyOrderRepository.createSupplyOrder sin implementación");
        }

        @Override
        public List<SupplyOrder> findByOwnerUserId(String ownerUserId) {
            return List.of();
        }

        @Override
        public List<SupplyOrder> findByApproverUserId(String approverUserId) {
            return List.of();
        }

        @Override
        public void updateSupplyOrderApprover(String orderId, String approverId, boolean approved, Date approvalDate,
                String rejectionReason) {
            log.info("Usando SupplyOrderRepository.updateSupplyOrderApprover sin implementación");
        }

        @Override
        public void updateSupplyOrder(SupplyOrder supplyOrder) {
            log.info("Usando SupplyOrderRepository.updateSupplyOrder sin implementación");
        }

        @Override
        public SupplyOrder findById(String orderId) {
            log.info("Usando SupplyOrderRepository.findById sin implementación");
            return null;
        }

        @Override
        public void assignProcurement(String orderId, String assigneeUserId, Date assignedAt) {
        }

        @Override
        public void rejectAssignment(String orderId, String assigneeUserId, String reason, Date rejectedAt) {
        }

        @Override
        public void updateSupplier(String orderId, SupplierInfo supplierInfo) {
        }

        @Override
        public void markReceived(String orderId, Date receivedAt) {
        }

        @Override
        public void saveSatisfactionReceipt(String orderId,
                co.com.datacom.domain.models.supplyorder.SatisfactionReceipt receipt) {
        }

        @Override
        public List<SupplyOrder> findByAssigneeUserId(String assigneeUserId) {
            return List.of();
        }

        @Override
        public List<SupplyOrder> findFullyApproved() {
            return List.of();
        }
    };

    @Bean
    @ConditionalOnMissingBean
    public AuditLogGateway auditLogGateway() {
        alertFakeBean("AuditLogGateway");
        return new AuditLogGateway() {
            @Override
            public void record(co.com.datacom.domain.models.audit.AuditEvent event) {
                log.info("Usando AuditLogGateway.record sin implementación");
            }

            @Override
            public java.util.List<co.com.datacom.domain.models.audit.AuditEvent> findByEntity(String entityType,
                    String entityId) {
                log.info("Usando AuditLogGateway.findByEntity sin implementación");
                return java.util.List.of();
            }
        };
    }

    @Bean
    @ConditionalOnMissingBean
    @Profile("fake")
    public PurchaseOrderRepository purchaseOrderRepository() {
        alertFakeBean("PurchaseOrderRepository");
        return purchaseOrderRepository;
    }

    private final PurchaseOrderRepository purchaseOrderRepository = new PurchaseOrderRepository() {
        @Override
        public void createPurchaseOrder(PurchaseOrder purchaseOrder) {
            log.info("Usando PurchaseOrderRepository.createPurchaseOrder sin implementación");
        }

        @Override
        public List<PurchaseOrder> findAll() {
            log.info("Usando PurchaseOrderRepository.findAll sin implementación");
            return List.of();
        }

        @Override
        public Optional<PurchaseOrder> findById(String id) {
            log.info("Usando PurchaseOrderRepository.findById sin implementación");
            return Optional.empty();
        }

        @Override
        public void updateStatus(String id, PurchaseOrderStatus newStatus) {
            log.info("Usando PurchaseOrderRepository.updateStatus sin implementación");
        }

        @Override
        public void update(PurchaseOrder purchaseOrder) {
            log.info("Usando PurchaseOrderRepository.update sin implementación");
        }
    };
}
