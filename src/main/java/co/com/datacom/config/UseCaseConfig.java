package co.com.datacom.config;

import co.com.datacom.domain.models.gateway.EmailGateway;
import co.com.datacom.domain.models.supplyplan.gateway.SupplyPlanRepository;
import co.com.datacom.domain.models.purchaseorder.gateway.PurchaseOrderRepository;
import co.com.datacom.domain.usecase.purchaseorder.CreatePurchaseOrderUseCase;
import co.com.datacom.domain.usecase.purchaseorder.GetAllPurchaseOrdersUseCase;
import co.com.datacom.domain.usecase.purchaseorder.GetPurchaseOrderByIdUseCase;
import co.com.datacom.domain.models.supplyorder.gateway.SupplyOrderRepository;
import co.com.datacom.domain.models.terceros.gateway.TerceroDomainGateway;
import co.com.datacom.domain.models.user.gateway.UserRepository;
import co.com.datacom.domain.usecase.project.SearchProjectUseCase;
import co.com.datacom.domain.models.audit.gateway.AuditLogGateway;
import co.com.datacom.domain.usecase.audit.GetAuditTrailUseCase;
import co.com.datacom.domain.usecase.audit.RecordAuditEventUseCase;
import co.com.datacom.domain.usecase.purchaseorder.GetPurchaseOrderDetailUseCase;
import co.com.datacom.domain.usecase.supplyorder.*;
import co.com.datacom.domain.usecase.supplyplan.*;
import co.com.datacom.domain.usecase.user.GetAllUsersUseCase;
import co.com.datacom.domain.models.supplier.gateway.SupplierRepository;
import co.com.datacom.domain.usecase.supplier.*;
import co.com.datacom.infrastructure.drivenAdapter.jpa.users.UserApproverDataRepository;
import co.com.datacom.repository.UsuarioRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCaseConfig {

    @Bean
    public CreateSupplyOrderUseCase createSupplyOrderUseCase(
            EmailGateway emailGateway,
            RecordAuditEventUseCase recordAuditEventUseCase,
            SupplyOrderRepository supplyOrderRepository,
            ValidateBudgetUseCase validateBudgetUseCase,
            UsuarioRepository userRepository) {
        return new CreateSupplyOrderUseCase(emailGateway, recordAuditEventUseCase,
                supplyOrderRepository, validateBudgetUseCase, userRepository);
    }

    @Bean
    public UpdateSupplyOrderUseCase updateSupplyOrderUseCase(
            SupplyOrderRepository repository,
            SupplyPlanRepository supplyPlanRepository,
            ValidateBudgetUseCase validateBudgetUseCase,
            RecordAuditEventUseCase recordAuditEventUseCase,
            EmailGateway emailGateway,
            UsuarioRepository userRepository) {
        return new UpdateSupplyOrderUseCase(repository, supplyPlanRepository,
                validateBudgetUseCase, recordAuditEventUseCase, emailGateway, userRepository);
    }

    @Bean
    public ManageSupplyOrderUseCase manageSupplyOrderUseCase(
            SupplyOrderRepository supplyOrderRepository,
            SupplyPlanRepository supplyPlanRepository,
            EmailGateway emailGateway,
            org.springframework.core.env.Environment env, ValidateBudgetUseCase validateBudgetUseCase,
            RecordAuditEventUseCase recordAuditEventUseCase) {
        return new ManageSupplyOrderUseCase(supplyOrderRepository, supplyPlanRepository, emailGateway,
                validateBudgetUseCase, recordAuditEventUseCase);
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
            SupplyOrderRepository supplyOrderRepository,
            UsuarioRepository usuarioRepository,
            TerceroDomainGateway terceroDomainGateway,
            EmailGateway emailGateway,
            RecordAuditEventUseCase recordAuditEventUseCase) {
        return new ApproveSupplyOrderUseCase(supplyOrderRepository, usuarioRepository, terceroDomainGateway,
                emailGateway, recordAuditEventUseCase);
    }

    @Bean
    public RejectSupplyOrderUseCase rejectSupplyOrderUseCase(
            SupplyOrderRepository supplyOrderRepository,
            UsuarioRepository usuarioRepository,
            TerceroDomainGateway terceroDomainGateway,
            EmailGateway emailGateway,
            RecordAuditEventUseCase recordAuditEventUseCase) {
        return new RejectSupplyOrderUseCase(supplyOrderRepository, usuarioRepository, terceroDomainGateway,
                emailGateway, recordAuditEventUseCase);
    }

    @Bean
    public GetApprovalLevelsUseCase getApprovalLevelsUseCase() {
        return new GetApprovalLevelsUseCase();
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

    @Bean
    public ValidateBudgetUseCase validateBudgetUseCase(SupplyPlanRepository supplyPlanRepository) {
        return new ValidateBudgetUseCase(supplyPlanRepository);
    }

    @Bean
    public CancelSupplyOrderUseCase cancelSupplyOrderUseCase(SupplyOrderRepository supplyOrderRepository) {
        return new CancelSupplyOrderUseCase(supplyOrderRepository);
    }

    @Bean
    public ReactivateSupplyOrderUseCase reactivateSupplyOrderUseCase(
            SupplyOrderRepository supplyOrderRepository,
            UsuarioRepository usuarioRepository,
            EmailGateway emailGateway,
            RecordAuditEventUseCase recordAuditEventUseCase) {
        return new ReactivateSupplyOrderUseCase(supplyOrderRepository, usuarioRepository, emailGateway,
                recordAuditEventUseCase);
    }

    // ===== Audit use cases
    @Bean
    public RecordAuditEventUseCase recordAuditEventUseCase(AuditLogGateway auditLogGateway) {
        return new RecordAuditEventUseCase(auditLogGateway);
    }

    @Bean
    public GetAuditTrailUseCase getAuditTrailUseCase(AuditLogGateway auditLogGateway) {
        return new GetAuditTrailUseCase(auditLogGateway);
    }

    // ===== PurchaseOrder use cases =====
    @Bean
    public CreatePurchaseOrderUseCase createPurchaseOrderUseCase(
            PurchaseOrderRepository purchaseOrderRepository,
            SupplyOrderRepository supplyOrderRepository) {
        return new CreatePurchaseOrderUseCase(purchaseOrderRepository, supplyOrderRepository);
    }

    @Bean
    public GetAllPurchaseOrdersUseCase getAllPurchaseOrdersUseCase(PurchaseOrderRepository purchaseOrderRepository) {
        return new GetAllPurchaseOrdersUseCase(purchaseOrderRepository);
    }

    @Bean
    public GetPurchaseOrderByIdUseCase getPurchaseOrderByIdUseCase(PurchaseOrderRepository purchaseOrderRepository,
            SupplierRepository supplierRepository) {
        return new GetPurchaseOrderByIdUseCase(purchaseOrderRepository, supplierRepository);
    }

    @Bean
    public GetPurchaseOrderDetailUseCase getPurchaseOrderDetailUseCase(
            PurchaseOrderRepository purchaseOrderRepository,
            SupplyOrderRepository supplyOrderRepository,
            SupplierRepository supplierRepository) {
        return new GetPurchaseOrderDetailUseCase(purchaseOrderRepository, supplyOrderRepository, supplierRepository);
    }

    // ===== Supplier use cases =====
    @Bean
    public CreateSupplierUseCase createSupplierUseCase(SupplierRepository supplierRepository) {
        return new CreateSupplierUseCase(supplierRepository);
    }

    @Bean
    public UpdateSupplierUseCase updateSupplierUseCase(SupplierRepository supplierRepository) {
        return new UpdateSupplierUseCase(supplierRepository);
    }

    @Bean
    public GetSupplierByIdUseCase getSupplierByIdUseCase(SupplierRepository supplierRepository) {
        return new GetSupplierByIdUseCase(supplierRepository);
    }

    @Bean
    public GetSuppliersUseCase getSuppliersUseCase(SupplierRepository supplierRepository) {
        return new GetSuppliersUseCase(supplierRepository);
    }

    @Bean
    public DeleteSupplierUseCase deleteSupplierUseCase(SupplierRepository supplierRepository) {
        return new DeleteSupplierUseCase(supplierRepository);
    }

    @Bean
    public SearchSuppliersUseCase searchSuppliersUseCase(SupplierRepository supplierRepository) {
        return new SearchSuppliersUseCase(supplierRepository);
    }

}
