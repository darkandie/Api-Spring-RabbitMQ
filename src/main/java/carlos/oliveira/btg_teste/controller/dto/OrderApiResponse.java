package carlos.oliveira.btg_teste.controller.dto;

import java.util.List;

public record OrderApiResponse<T>(List<T> data, PaginationResponse pagination) {
}
