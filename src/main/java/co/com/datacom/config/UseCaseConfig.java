package co.com.datacom.config;

import co.com.datacom.domain.models.gateway.EmailGateway;
import co.com.datacom.domain.models.project.gateway.ProjectRepository;
import co.com.datacom.domain.models.supplyorder.gateway.SupplyOrderRepository;
import co.com.datacom.domain.models.user.gateway.UserRepository;
import co.com.datacom.domain.usecase.project.SearchProjectUseCase;
import co.com.datacom.domain.usecase.supplyorder.ApproveSupplyOrderUseCase;
import co.com.datacom.domain.usecase.supplyorder.CreateSupplyOrderUseCase;
import co.com.datacom.domain.usecase.supplyorder.GetSupplyOrdersByOwnerUseCase;
import co.com.datacom.domain.usecase.supplyorder.GetSupplyOrdersForApprovalUseCase;
import co.com.datacom.domain.usecase.supplyorder.RejectSupplyOrderUseCase;
import co.com.datacom.domain.usecase.user.GetAllUsersUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCaseConfig {

    @Bean
    public CreateSupplyOrderUseCase createSupplyOrderUseCase(
            SupplyOrderRepository supplyOrderRepository,
            ProjectRepository projectRepository,
            EmailGateway emailGateway
    ){
        return new CreateSupplyOrderUseCase(supplyOrderRepository, projectRepository, emailGateway);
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
            ProjectRepository projectRepository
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

}
