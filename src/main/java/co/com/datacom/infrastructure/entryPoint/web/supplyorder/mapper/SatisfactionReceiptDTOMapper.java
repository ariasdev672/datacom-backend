package co.com.datacom.infrastructure.entryPoint.web.supplyorder.mapper;

import co.com.datacom.domain.models.supplyorder.SatisfactionReceipt;
import co.com.datacom.infrastructure.entryPoint.web.supplyorder.dto.SatisfactionReceiptDTO;

public class SatisfactionReceiptDTOMapper {
    private SatisfactionReceiptDTOMapper() {
    }

    public static SatisfactionReceipt toEntity(SatisfactionReceiptDTO dto) {
        if (dto == null)
            return null;
        return SatisfactionReceipt.builder()
                .receivedAt(dto.getReceivedAt())
                .accepted(dto.isAccepted())
                .rating(dto.getRating())
                .comments(dto.getComments())
                .ownerUserId(dto.getOwnerUserId())
                .build();
    }

    public static SatisfactionReceiptDTO toDTO(SatisfactionReceipt receipt) {
        if (receipt == null)
            return null;
        return SatisfactionReceiptDTO.builder()
                .receivedAt(receipt.getReceivedAt())
                .accepted(receipt.isAccepted())
                .rating(receipt.getRating())
                .comments(receipt.getComments())
                .ownerUserId(receipt.getOwnerUserId())
                .build();
    }
}
