package hypa_user_service.dto.request


import jakarta.validation.constraints.NotNull

data class SwitchModeRequest(

    @field:NotNull(message = "Mode is required")
    val mode: String
)