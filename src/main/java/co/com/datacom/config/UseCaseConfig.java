package co.com.datacom.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.fasterxml.jackson.databind.ObjectMapper;

import co.com.datacom.domain.models.audit.gateway.AuditLogGateway;
import co.com.datacom.domain.models.gateway.EmailGateway;
import co.com.datacom.domain.models.proveedor.gateway.ProveedorMaestroRepository;
import co.com.datacom.domain.models.purchaseorder.gateway.PurchaseOrderRepository;
import co.com.datacom.domain.models.solicitudviaje.gateway.SolicitudViajeRepository;
import co.com.datacom.domain.models.supplier.gateway.SupplierRepository;
import co.com.datacom.domain.models.suppliercomparison.gateway.SupplierComparisonRepository;
import co.com.datacom.domain.models.supplyorder.gateway.SupplyOrderRepository;
import co.com.datacom.domain.models.supplyplan.gateway.SupplyPlanRepository;
import co.com.datacom.domain.models.supplyrequest.gateway.SupplyRequestRepository;
import co.com.datacom.domain.models.talentohumano.gateway.ColaboradorRepository;
import co.com.datacom.domain.models.terceros.gateway.TerceroDomainGateway;
import co.com.datacom.domain.models.user.gateway.UserRepository;
import co.com.datacom.domain.usecase.audit.GetAuditTrailUseCase;
import co.com.datacom.domain.usecase.audit.RecordAuditEventUseCase;
import co.com.datacom.domain.usecase.project.SearchProjectUseCase;
import co.com.datacom.domain.usecase.proveedor.ProveedorMaestroUseCase;
import co.com.datacom.domain.usecase.purchaseorder.ClosePurchaseOrderUseCase;
import co.com.datacom.domain.usecase.purchaseorder.CreatePurchaseOrderUseCase;
import co.com.datacom.domain.usecase.purchaseorder.UpdatePurchaseOrderUseCase;
import co.com.datacom.domain.usecase.purchaseorder.GetAllPurchaseOrdersUseCase;
import co.com.datacom.domain.usecase.purchaseorder.GetPurchaseOrderByIdUseCase;
import co.com.datacom.domain.usecase.purchaseorder.GetPurchaseOrderDetailUseCase;
import co.com.datacom.domain.usecase.requisicion.CreateRequisicionUseCase;
import co.com.datacom.domain.usecase.requisicion.DeleteRequisicionUseCase;
import co.com.datacom.domain.usecase.requisicion.GetAllRequisicionesUseCase;
import co.com.datacom.domain.usecase.requisicion.GetRequisicionByIdUseCase;
import co.com.datacom.domain.usecase.requisicion.UpdateRequisicionItemsUseCase;
import co.com.datacom.domain.usecase.requisicion.UpdateRequisicionStatusUseCase;
import co.com.datacom.domain.usecase.requisicion.UpdateRequisicionUseCase;
import co.com.datacom.domain.models.requisicion.gateway.RequisicionRepository;
import co.com.datacom.domain.usecase.solicitudviaje.SolicitudViajeUseCase;
import co.com.datacom.domain.usecase.supplier.CreateSupplierUseCase;
import co.com.datacom.domain.usecase.supplier.DeleteSupplierUseCase;
import co.com.datacom.domain.usecase.supplier.GetSupplierByIdUseCase;
import co.com.datacom.domain.usecase.supplier.GetSuppliersUseCase;
import co.com.datacom.domain.usecase.supplier.SearchSuppliersUseCase;
import co.com.datacom.domain.usecase.supplier.UpdateSupplierUseCase;
import co.com.datacom.domain.usecase.suppliercomparison.CreateSupplierComparisonUseCase;
import co.com.datacom.domain.usecase.suppliercomparison.DeleteSupplierComparisonUseCase;
import co.com.datacom.domain.usecase.suppliercomparison.GetAllSupplierComparisonsUseCase;
import co.com.datacom.domain.usecase.suppliercomparison.GetSupplierComparisonByIdUseCase;
import co.com.datacom.domain.usecase.suppliercomparison.UpdateSupplierComparisonUseCase;
import co.com.datacom.domain.usecase.supplyorder.ApproveSupplyOrderUseCase;
import co.com.datacom.domain.usecase.supplyorder.AssignSupplyOrderUseCase;
import co.com.datacom.domain.usecase.supplyorder.CancelSupplyOrderUseCase;
import co.com.datacom.domain.usecase.supplyorder.CreateSupplyOrderUseCase;
import co.com.datacom.domain.usecase.supplyorder.GetApprovalLevelsUseCase;
import co.com.datacom.domain.usecase.supplyorder.GetFullyApprovedSupplyOrdersUseCase;
import co.com.datacom.domain.usecase.supplyorder.GetSupplyOrderByIdUseCase;
import co.com.datacom.domain.usecase.supplyorder.GetSupplyOrdersByOwnerUseCase;
import co.com.datacom.domain.usecase.supplyorder.GetSupplyOrdersForApprovalUseCase;
import co.com.datacom.domain.usecase.supplyorder.GetUserApproversUseCase;
import co.com.datacom.domain.usecase.supplyorder.ManageSupplyOrderUseCase;
import co.com.datacom.domain.usecase.supplyorder.MarkOrderReceivedUseCase;
import co.com.datacom.domain.usecase.supplyorder.ReactivateSupplyOrderUseCase;
import co.com.datacom.domain.usecase.supplyorder.RecordSatisfactionReceiptUseCase;
import co.com.datacom.domain.usecase.supplyorder.RejectAssignedSupplyOrderUseCase;
import co.com.datacom.domain.usecase.supplyorder.RejectSupplyOrderUseCase;
import co.com.datacom.domain.usecase.supplyorder.UpdateSupplierForSupplyOrderUseCase;
import co.com.datacom.domain.usecase.supplyorder.UpdateSupplyOrderUseCase;
import co.com.datacom.domain.usecase.supplyorder.ValidateBudgetUseCase;
import co.com.datacom.domain.usecase.supplyplan.CreateSupplyPlanUseCase;
import co.com.datacom.domain.usecase.services.SupplyPlanAuditService;
import co.com.datacom.domain.usecase.services.SupplyPlanValidator;
import co.com.datacom.domain.usecase.supplyplan.DeleteSupplyPlanUseCase;
import co.com.datacom.domain.usecase.supplyplan.GetSupplyPlansUseCase;
import co.com.datacom.domain.usecase.supplyplan.LinkSupplyOrderToPlanUseCase;
import co.com.datacom.domain.usecase.supplyplan.ManageSupplyPlanItemsUseCase;
import co.com.datacom.domain.usecase.supplyplan.UpdateSupplyPlanUseCase;
import co.com.datacom.domain.usecase.supplyrequest.CreateSupplyRequestUseCase;
import co.com.datacom.domain.usecase.supplyrequest.DeleteSupplyRequestUseCase;
import co.com.datacom.domain.usecase.supplyrequest.GetAllSupplyRequestsUseCase;
import co.com.datacom.domain.usecase.supplyrequest.GetSupplyRequestByIdUseCase;
import co.com.datacom.domain.usecase.supplyrequest.UpdateSupplyRequestStatusUseCase;
import co.com.datacom.domain.usecase.supplyrequest.UpdateSupplyRequestOrderNameUseCase;
import co.com.datacom.domain.usecase.supplyrequest.UpdateSupplyRequestUseCase;
import co.com.datacom.repository.IRubroRepository;
import co.com.datacom.domain.usecase.access.CheckUsernameAvailabilityUseCase;
import co.com.datacom.domain.usecase.access.CreateUserAccessUseCase;
import co.com.datacom.domain.usecase.access.GenerateAccessTokenUseCase;
import co.com.datacom.domain.usecase.access.GetAccessStatusUseCase;
import co.com.datacom.domain.usecase.access.SearchCollaboratorsWithoutAccessUseCase;
import co.com.datacom.domain.usecase.access.SuggestUsernameUseCase;
import co.com.datacom.domain.usecase.access.UpdateUserAccessUseCase;
import co.com.datacom.domain.models.access.gateway.UserAccessRepository;
import co.com.datacom.domain.models.access.gateway.UsernameRegistry;
import co.com.datacom.domain.usecase.talentohumano.CreateColaboradorUseCase;
import co.com.datacom.domain.usecase.talentohumano.DeleteColaboradorUseCase;
import co.com.datacom.domain.usecase.talentohumano.GetAllColaboradoresUseCase;
import co.com.datacom.domain.usecase.talentohumano.UpdateColaboradorUseCase;
import org.springframework.security.crypto.password.PasswordEncoder;
import jakarta.validation.Validator;
import co.com.datacom.domain.usecase.terceros.DeleteTerceroUseCase;
import co.com.datacom.domain.usecase.terceros.GetTerceroByIdUseCase;
import co.com.datacom.domain.usecase.terceros.GetTercerosUseCase;
import co.com.datacom.domain.usecase.terceros.RegisterMassiveTercerosUseCase;
import co.com.datacom.domain.usecase.terceros.RegisterTerceroUseCase;
import co.com.datacom.domain.models.purchaser.gateway.PurchaserRepository;
import co.com.datacom.domain.models.purchaseservice.gateway.PurchaseServiceRepository;
import co.com.datacom.domain.usecase.purchaseservice.CreatePurchaseServiceUseCase;
import co.com.datacom.domain.usecase.purchaseservice.DeletePurchaseServiceUseCase;
import co.com.datacom.domain.usecase.purchaseservice.GetPurchaseServiceByIdUseCase;
import co.com.datacom.domain.usecase.purchaseservice.GetPurchaseServicesByIdQuoteUseCase;
import co.com.datacom.domain.usecase.purchaseservice.GetPurchaseServicesUseCase;
import co.com.datacom.domain.usecase.purchaseservice.UpdatePurchaseServiceUseCase;
import co.com.datacom.domain.usecase.purchaser.CreatePurchaserUseCase;
import co.com.datacom.domain.usecase.purchaser.UpdatePurchaserUseCase;
import co.com.datacom.domain.usecase.purchaser.GetPurchaserByIdUseCase;
import co.com.datacom.domain.usecase.purchaser.GetPurchasersUseCase;
import co.com.datacom.domain.usecase.purchaser.DeletePurchaserUseCase;
import co.com.datacom.domain.usecase.user.GetAllUsersUseCase;
import co.com.datacom.infrastructure.drivenAdapter.jpa.users.UserApproverDataRepository;
import co.com.datacom.repository.UsuarioRepository;


@Configuration
public class UseCaseConfig {

    @Bean
    public CreateSupplyOrderUseCase createSupplyOrderUseCase(
            EmailGateway emailGateway,
            RecordAuditEventUseCase recordAuditEventUseCase,
            SupplyOrderRepository supplyOrderRepository,
            ValidateBudgetUseCase validateBudgetUseCase,
            UsuarioRepository userRepository, ObjectMapper objectMapper) {
        return new CreateSupplyOrderUseCase(emailGateway, recordAuditEventUseCase,
                supplyOrderRepository, validateBudgetUseCase, userRepository, objectMapper);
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
            SupplyPlanRepository supplyPlanRepository,
            SupplyPlanValidator supplyPlanValidator,
            SupplyPlanAuditService supplyPlanAuditService) {
        return new DeleteSupplyPlanUseCase(supplyPlanRepository, supplyPlanValidator, supplyPlanAuditService);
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
    public AssignSupplyOrderUseCase assignSupplyOrderUseCase(
            SupplyOrderRepository supplyOrderRepository,
            UsuarioRepository userRepository,
            TerceroDomainGateway terceroDomainGateway,
            EmailGateway emailGateway,
            RecordAuditEventUseCase recordAuditEventUseCase) {
        return new AssignSupplyOrderUseCase(supplyOrderRepository, userRepository, terceroDomainGateway, emailGateway,
                recordAuditEventUseCase);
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

    @Bean
    public ClosePurchaseOrderUseCase closePurchaseOrderUseCase(
            PurchaseOrderRepository purchaseOrderRepository) {
        return new ClosePurchaseOrderUseCase(purchaseOrderRepository);
    }

    @Bean
    public UpdatePurchaseOrderUseCase updatePurchaseOrderUseCase(
            PurchaseOrderRepository purchaseOrderRepository) {
        return new UpdatePurchaseOrderUseCase(purchaseOrderRepository);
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

    // ===== Supplier comparison use cases =====
    @Bean
    public CreateSupplierComparisonUseCase createSupplierComparisonUseCase(
            SupplierComparisonRepository supplierComparisonRepository) {
        return new CreateSupplierComparisonUseCase(supplierComparisonRepository);
    }

    @Bean
    public GetAllSupplierComparisonsUseCase getAllSupplierComparisonsUseCase(
            SupplierComparisonRepository supplierComparisonRepository) {
        return new GetAllSupplierComparisonsUseCase(supplierComparisonRepository);
    }

    @Bean
    public GetSupplierComparisonByIdUseCase getSupplierComparisonByIdUseCase(
            SupplierComparisonRepository supplierComparisonRepository) {
        return new GetSupplierComparisonByIdUseCase(supplierComparisonRepository);
    }

    @Bean
    public UpdateSupplierComparisonUseCase updateSupplierComparisonUseCase(
            SupplierComparisonRepository supplierComparisonRepository) {
        return new UpdateSupplierComparisonUseCase(supplierComparisonRepository);
    }

    @Bean
    public DeleteSupplierComparisonUseCase deleteSupplierComparisonUseCase(
            SupplierComparisonRepository supplierComparisonRepository) {
        return new DeleteSupplierComparisonUseCase(supplierComparisonRepository);
    }

    // ==== Supply Request Use Cases ====
    @Bean
    public CreateSupplyRequestUseCase createSupplyRequestUseCase(SupplyRequestRepository repository) {
        return new CreateSupplyRequestUseCase(repository);
    }

    @Bean
    public GetAllSupplyRequestsUseCase getAllSupplyRequestsUseCase(SupplyRequestRepository repository) {
        return new GetAllSupplyRequestsUseCase(repository);
    }

    @Bean
    public GetSupplyRequestByIdUseCase getSupplyRequestByIdUseCase(SupplyRequestRepository repository) {
        return new GetSupplyRequestByIdUseCase(repository);
    }

    @Bean
    public UpdateSupplyRequestStatusUseCase updateSupplyRequestStatusUseCase(
            SupplyRequestRepository repository, IRubroRepository rubroRepository) {
        return new UpdateSupplyRequestStatusUseCase(repository, rubroRepository);
    }

    @Bean
    public UpdateSupplyRequestUseCase updateSupplyRequestUseCase(SupplyRequestRepository repository) {
        return new UpdateSupplyRequestUseCase(repository);
    }

    @Bean
    public UpdateSupplyRequestOrderNameUseCase updateSupplyRequestOrderNameUseCase(
            SupplyRequestRepository repository) {
        return new UpdateSupplyRequestOrderNameUseCase(repository);
    }

    @Bean
    public DeleteSupplyRequestUseCase deleteSupplyRequestUseCase(SupplyRequestRepository repository) {
        return new DeleteSupplyRequestUseCase(repository);
    }

    // ==== Talento Humano Use Cases ====
    @Bean
    public CreateColaboradorUseCase createColaboradorUseCase(ColaboradorRepository repository) {
        return new CreateColaboradorUseCase(repository);
    }

    @Bean
    public GetAllColaboradoresUseCase getAllColaboradoresUseCase(ColaboradorRepository repository) {
        return new GetAllColaboradoresUseCase(repository);
    }

    @Bean
    public DeleteColaboradorUseCase deleteColaboradorUseCase(ColaboradorRepository repository) {
        return new DeleteColaboradorUseCase(repository);
    }

    @Bean
    public UpdateColaboradorUseCase updateColaboradorUseCase(ColaboradorRepository repository) {
        return new UpdateColaboradorUseCase(repository);
    }

    // ==== Terceros Use Cases ====
    @Bean
    public RegisterTerceroUseCase registerTerceroUseCase(TerceroDomainGateway gateway) {
        return new RegisterTerceroUseCase(gateway);
    }

    @Bean
    public RegisterMassiveTercerosUseCase registerMassiveTercerosUseCase(TerceroDomainGateway gateway) {
        return new RegisterMassiveTercerosUseCase(gateway);
    }

    @Bean
    public GetTercerosUseCase getTercerosUseCase(TerceroDomainGateway gateway) {
        return new GetTercerosUseCase(gateway);
    }

    @Bean
    public GetTerceroByIdUseCase getTerceroByIdUseCase(TerceroDomainGateway gateway) {
        return new GetTerceroByIdUseCase(gateway);
    }

    @Bean
    public DeleteTerceroUseCase deleteTerceroUseCase(TerceroDomainGateway gateway) {
        return new DeleteTerceroUseCase(gateway);
    }

    // ==== Requisicion de compras Use Cases ====
    @Bean
    public CreateRequisicionUseCase createRequisicionUseCase(RequisicionRepository repository) {
        return new CreateRequisicionUseCase(repository);
    }

    @Bean
    public GetAllRequisicionesUseCase getAllRequisicionesUseCase(RequisicionRepository repository) {
        return new GetAllRequisicionesUseCase(repository);
    }

    @Bean
    public GetRequisicionByIdUseCase getRequisicionByIdUseCase(RequisicionRepository repository) {
        return new GetRequisicionByIdUseCase(repository);
    }

    @Bean
    public UpdateRequisicionUseCase updateRequisicionUseCase(RequisicionRepository repository) {
        return new UpdateRequisicionUseCase(repository);
    }

    @Bean
    public UpdateRequisicionItemsUseCase updateRequisicionItemsUseCase(RequisicionRepository repository) {
        return new UpdateRequisicionItemsUseCase(repository);
    }

    @Bean
    public UpdateRequisicionStatusUseCase updateRequisicionStatusUseCase(RequisicionRepository repository) {
        return new UpdateRequisicionStatusUseCase(repository);
    }

    @Bean
    public DeleteRequisicionUseCase deleteRequisicionUseCase(RequisicionRepository repository) {
        return new DeleteRequisicionUseCase(repository);
    }

    // ==== Proveedor Maestro Use Cases ====
    @Bean
    public ProveedorMaestroUseCase proveedorMaestroUseCase(ProveedorMaestroRepository repository) {
        return new ProveedorMaestroUseCase(repository);
    }

    // ==== Solicitud de Viaje Use Cases ====
    @Bean
    public SolicitudViajeUseCase solicitudViajeUseCase(SolicitudViajeRepository repository) {
        return new SolicitudViajeUseCase(repository);
    }

    // ==== User Access Use Cases ====
    @Bean
    public SearchCollaboratorsWithoutAccessUseCase searchCollaboratorsWithoutAccessUseCase(
            ColaboradorRepository colaboradorRepository,
            UserAccessRepository userAccessRepository) {
        return new SearchCollaboratorsWithoutAccessUseCase(colaboradorRepository, userAccessRepository);
    }

    @Bean
    public SuggestUsernameUseCase suggestUsernameUseCase(
            ColaboradorRepository colaboradorRepository,
            UsernameRegistry usernameRegistry) {
        return new SuggestUsernameUseCase(colaboradorRepository, usernameRegistry);
    }

    @Bean
    public CheckUsernameAvailabilityUseCase checkUsernameAvailabilityUseCase(
            UsernameRegistry usernameRegistry) {
        return new CheckUsernameAvailabilityUseCase(usernameRegistry);
    }

    @Bean
    public GenerateAccessTokenUseCase generateAccessTokenUseCase() {
        return new GenerateAccessTokenUseCase();
    }

    @Bean
    public GetAccessStatusUseCase getAccessStatusUseCase(
            UserAccessRepository userAccessRepository) {
        return new GetAccessStatusUseCase(userAccessRepository);
    }

    @Bean
    public CreateUserAccessUseCase createUserAccessUseCase(
            UserAccessRepository userAccessRepository,
            UsernameRegistry usernameRegistry,
            ColaboradorRepository colaboradorRepository,
            PasswordEncoder passwordEncoder,
            GenerateAccessTokenUseCase generateAccessTokenUseCase) {
        return new CreateUserAccessUseCase(
                userAccessRepository, usernameRegistry, colaboradorRepository, passwordEncoder, generateAccessTokenUseCase);
    }

    @Bean
    public UpdateUserAccessUseCase updateUserAccessUseCase(
            UserAccessRepository userAccessRepository,
            UsernameRegistry usernameRegistry,
            ColaboradorRepository colaboradorRepository,
            PasswordEncoder passwordEncoder) {
        return new UpdateUserAccessUseCase(
                userAccessRepository, usernameRegistry, colaboradorRepository, passwordEncoder);
    }

    @Bean
    public CreatePurchaserUseCase createPurchaserUseCase(PurchaserRepository purchaserRepository) {
        return new CreatePurchaserUseCase(purchaserRepository);
    }

    @Bean
    public UpdatePurchaserUseCase updatePurchaserUseCase(PurchaserRepository purchaserRepository) {
        return new UpdatePurchaserUseCase(purchaserRepository);
    }

    @Bean
    public GetPurchaserByIdUseCase getPurchaserByIdUseCase(PurchaserRepository purchaserRepository) {
        return new GetPurchaserByIdUseCase(purchaserRepository);
    }

    @Bean
    public GetPurchasersUseCase getPurchasersUseCase(PurchaserRepository purchaserRepository) {
        return new GetPurchasersUseCase(purchaserRepository);
    }

    @Bean
    public DeletePurchaserUseCase deletePurchaserUseCase(PurchaserRepository purchaserRepository) {
        return new DeletePurchaserUseCase(purchaserRepository);
    }

    @Bean
    public CreatePurchaseServiceUseCase createPurchaseServiceUseCase(PurchaseServiceRepository purchaseServiceRepository) {
        return new CreatePurchaseServiceUseCase(purchaseServiceRepository);
    }

    @Bean
    public GetPurchaseServiceByIdUseCase getPurchaseServiceByIdUseCase(PurchaseServiceRepository purchaseServiceRepository) {
        return new GetPurchaseServiceByIdUseCase(purchaseServiceRepository);
    }

    @Bean
    public GetPurchaseServicesUseCase getPurchaseServicesUseCase(PurchaseServiceRepository purchaseServiceRepository) {
        return new GetPurchaseServicesUseCase(purchaseServiceRepository);
    }

    @Bean
    public GetPurchaseServicesByIdQuoteUseCase getPurchaseServicesByIdQuoteUseCase(PurchaseServiceRepository purchaseServiceRepository) {
        return new GetPurchaseServicesByIdQuoteUseCase(purchaseServiceRepository);
    }

    @Bean
    public UpdatePurchaseServiceUseCase updatePurchaseServiceUseCase(PurchaseServiceRepository purchaseServiceRepository) {
        return new UpdatePurchaseServiceUseCase(purchaseServiceRepository);
    }

    @Bean
    public DeletePurchaseServiceUseCase deletePurchaseServiceUseCase(PurchaseServiceRepository purchaseServiceRepository) {
        return new DeletePurchaseServiceUseCase(purchaseServiceRepository);
    }
}
