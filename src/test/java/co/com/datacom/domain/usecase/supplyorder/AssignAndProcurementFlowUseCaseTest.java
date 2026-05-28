package co.com.datacom.domain.usecase.supplyorder;

import co.com.datacom.domain.models.gateway.EmailGateway;
import co.com.datacom.domain.models.shared.SupplierInfo;
import co.com.datacom.domain.models.supplyorder.*;
import co.com.datacom.domain.models.supplyorder.gateway.SupplyOrderRepository;
import co.com.datacom.domain.models.terceros.gateway.TerceroDomainGateway;
import co.com.datacom.domain.usecase.audit.RecordAuditEventUseCase;
import co.com.datacom.repository.UsuarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Date;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AssignAndProcurementFlowUseCaseTest {

        @Mock
        private SupplyOrderRepository repository;
        @Mock
        private UsuarioRepository userRepository;
        @Mock
        private TerceroDomainGateway terceroDomainGateway;
        @Mock
        private EmailGateway emailGateway;
        @Mock
        private RecordAuditEventUseCase recordAuditEventUseCase;

        private AssignSupplyOrderUseCase assign;
        private RejectAssignedSupplyOrderUseCase reject;
        private UpdateSupplierForSupplyOrderUseCase updateSupplier;
        private MarkOrderReceivedUseCase markReceived;
        private RecordSatisfactionReceiptUseCase recordReceipt;

        @BeforeEach
        void setUp() {
                assign = new AssignSupplyOrderUseCase(repository, userRepository, terceroDomainGateway, emailGateway,
                                recordAuditEventUseCase);
                reject = new RejectAssignedSupplyOrderUseCase(repository);
                updateSupplier = new UpdateSupplierForSupplyOrderUseCase(repository);
                markReceived = new MarkOrderReceivedUseCase(repository);
                recordReceipt = new RecordSatisfactionReceiptUseCase(repository);
        }

        @Test
        void fullProcurementFlowShouldWork() {
                SupplyOrder order = SupplyOrderTestDataBuilder.createValidSupplyOrder();
                // simulate approved approvers
                order = order.toBuilder()
                                .approvers(order.getApprovers().stream()
                                                .map(a -> a.toBuilder().approved(true).approvalDate(new Date()).build())
                                                .toList())
                                .build();

                when(repository.findById(order.getId())).thenReturn(order);

                // Assign
                assign.execute(order.getId(), "assignee-1");
                verify(repository).assignProcurement(eq(order.getId()), eq("assignee-1"), any(Date.class));

                // Reject (by assignee)
                when(repository.findById(order.getId()))
                                .thenReturn(order.toBuilder()
                                                .assignment(AssignmentInfo.builder().userId("assignee-1").build())
                                                .build());
                reject.execute(order.getId(), "assignee-1", "Falta información");
                verify(repository).rejectAssignment(eq(order.getId()), eq("assignee-1"), eq("Falta información"),
                                any(Date.class));

                // Update supplier (by leader; we bypass auth with TODO in use case)
                when(repository.findById(order.getId()))
                                .thenReturn(order.toBuilder()
                                                .assignment(AssignmentInfo.builder().userId("assignee-1").build())
                                                .build());
                SupplierInfo supplier = SupplierInfo.builder().name("Proveedor XYZ").nit("900000000-1")
                                .email("ventas@xyz.com")
                                .build();
                updateSupplier.execute(order.getId(), supplier, "leader-1");
                verify(repository).updateSupplier(order.getId(), supplier);

                // Mark received (by assignee)
                when(repository.findById(order.getId()))
                                .thenReturn(order.toBuilder()
                                                .assignment(AssignmentInfo.builder().userId("assignee-1").build())
                                                .build());
                markReceived.execute(order.getId(), "assignee-1");
                verify(repository).markReceived(eq(order.getId()), any(Date.class));

                // Record receipt (by owner)
                when(repository.findById(order.getId())).thenReturn(order);
                SatisfactionReceipt receipt = SatisfactionReceipt.builder().accepted(true)
                                .ownerUserId(order.getOwnerUserId())
                                .build();
                recordReceipt.execute(order.getId(), order.getOwnerUserId(), receipt);
                verify(repository).saveSatisfactionReceipt(order.getId(), receipt);
        }
}
