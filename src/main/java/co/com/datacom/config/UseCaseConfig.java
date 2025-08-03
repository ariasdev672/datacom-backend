package co.com.datacom.config;

import co.com.datacom.domain.models.gateway.EmailGateway;
import co.com.datacom.domain.models.supplyplan.gateway.SupplyPlanRepository;
import co.com.datacom.domain.models.supplyorder.gateway.SupplyOrderRepository;
import co.com.datacom.domain.models.user.gateway.UserRepository;
import co.com.datacom.domain.usecase.project.SearchProjectUseCase;
import co.com.datacom.domain.usecase.supplyorder.ApproveSupplyOrderUseCase;
import co.com.datacom.domain.usecase.supplyorder.CreateSupplyOrderUseCase;
import co.com.datacom.domain.usecase.supplyorder.GetApprovalLevelsUseCase;
import co.com.datacom.domain.usecase.supplyorder.GetSupplyOrdersByOwnerUseCase;
import co.com.datacom.domain.usecase.supplyorder.GetSupplyOrdersForApprovalUseCase;
import co.com.datacom.domain.usecase.supplyorder.GetUserApproversUseCase;
import co.com.datacom.domain.usecase.supplyorder.RejectSupplyOrderUseCase;
import co.com.datacom.domain.usecase.supplyplan.*;
import co.com.datacom.domain.usecase.user.GetAllUsersUseCase;
import co.com.datacom.infrastructure.drivenAdapter.jpa.users.UserApproverDataRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCaseConfig {

    @Bean
    public CreateSupplyOrderUseCase createSupplyOrderUseCase(
            SupplyOrderRepository supplyOrderRepository,
            SupplyPlanRepository supplyPlanRepository,
            EmailGateway emailGateway
    ){
        return new CreateSupplyOrderUseCase(supplyOrderRepository, supplyPlanRepository, emailGateway);
    }

    @Bean
    public GetSupplyOrdersByOwnerUseCase getSupplyOrdersByOwnerUseCase(
            SupplyOrderRepository supplyOrderRepository
    ){
        return new GetSupplyOrdersByOwnerUseCase(supplyOrderRepository);
    }

    @Bean
    public GetSupplyOrdersForApprovalUseCase getSupplyOrdersForApprovalUseCase(
            SupplyOrderRepository supplyOrderRepository
    ){
        return new GetSupplyOrdersForApprovalUseCase(supplyOrderRepository);
    }

    @Bean
    public SearchProjectUseCase searchProjectUseCase(
            co.com.datacom.domain.models.project.gateway.ProjectRepository projectRepository
    ){
        return new SearchProjectUseCase(projectRepository);
    }

    @Bean
    public GetAllUsersUseCase getAllUsersUseCase(
            UserRepository userRepository
    ){
        return new GetAllUsersUseCase(userRepository);
    }

    @Bean
    public ApproveSupplyOrderUseCase approveSupplyOrderUseCase(
            SupplyOrderRepository supplyOrderRepository
    ){
        return new ApproveSupplyOrderUseCase(supplyOrderRepository);
    }

    @Bean
    public RejectSupplyOrderUseCase rejectSupplyOrderUseCase(
            SupplyOrderRepository supplyOrderRepository
    ){
        return new RejectSupplyOrderUseCase(supplyOrderRepository);
    }

    @Bean
    public GetApprovalLevelsUseCase getApprovalLevelsUseCase(){
        return new GetApprovalLevelsUseCase();
    }

    @Bean
    public GetUserApproversUseCase getUserApproversUseCase(
            UserApproverDataRepository userApproverDataRepository
    ){
        return new GetUserApproversUseCase(userApproverDataRepository);
    }

    // ================ SupplyPlan Use Cases ================

    @Bean
    public CreateSupplyPlanUseCase createSupplyPlanUseCase(
            SupplyPlanRepository supplyPlanRepository
    ){
        return new CreateSupplyPlanUseCase(supplyPlanRepository);
    }

    @Bean
    public GetSupplyPlansUseCase getSupplyPlansUseCase(
            SupplyPlanRepository supplyPlanRepository
    ){
        return new GetSupplyPlansUseCase(supplyPlanRepository);
    }

    @Bean
    public UpdateSupplyPlanUseCase updateSupplyPlanUseCase(
            SupplyPlanRepository supplyPlanRepository
    ){
        return new UpdateSupplyPlanUseCase(supplyPlanRepository);
    }

    @Bean
    public DeleteSupplyPlanUseCase deleteSupplyPlanUseCase(
            SupplyPlanRepository supplyPlanRepository
    ){
        return new DeleteSupplyPlanUseCase(supplyPlanRepository);
    }

    @Bean
    public ManageSupplyPlanItemsUseCase manageSupplyPlanItemsUseCase(
            SupplyPlanRepository supplyPlanRepository
    ){
        return new ManageSupplyPlanItemsUseCase(supplyPlanRepository);
    }

    @Bean
    public LinkSupplyOrderToPlanUseCase linkSupplyOrderToPlanUseCase(
            SupplyPlanRepository supplyPlanRepository
    ){
        return new LinkSupplyOrderToPlanUseCase(supplyPlanRepository);
    }

}
