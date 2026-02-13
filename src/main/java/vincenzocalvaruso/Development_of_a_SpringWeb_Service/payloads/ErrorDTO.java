package vincenzocalvaruso.Development_of_a_SpringWeb_Service.payloads;

import java.time.LocalDateTime;

public record ErrorDTO(String message, LocalDateTime timestamp) {
}
