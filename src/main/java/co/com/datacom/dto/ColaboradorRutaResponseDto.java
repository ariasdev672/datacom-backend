package co.com.datacom.dto;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ColaboradorRutaResponseDto {
    private String colaboradorId;
    private List<RutaItem> rutas;

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class RutaItem {
        private Long id;
        private String rutaPath;
        private String rutaNombre;
    }
}
