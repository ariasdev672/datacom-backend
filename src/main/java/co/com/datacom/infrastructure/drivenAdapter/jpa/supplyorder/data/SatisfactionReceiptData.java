package co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder.data;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Calendar;

@Embeddable
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SatisfactionReceiptData {
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "receipt_received_at")
    private Calendar receivedAt;

    @Column(name = "receipt_accepted")
    private Boolean accepted;

    @Column(name = "receipt_rating")
    private Integer rating;

    @Column(name = "receipt_comments", columnDefinition = "TEXT")
    private String comments;

    @Column(name = "receipt_owner_user_id")
    private String ownerUserId;
}
