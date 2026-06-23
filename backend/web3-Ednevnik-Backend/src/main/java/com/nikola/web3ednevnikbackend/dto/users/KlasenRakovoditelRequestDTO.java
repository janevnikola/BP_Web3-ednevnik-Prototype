package com.nikola.web3ednevnikbackend.dto.users;


import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.UUID;

@Data
@AllArgsConstructor
public class KlasenRakovoditelRequestDTO {

    @NotNull(message = "Наставникот мора да биде избран")
    private UUID nastavnikId;
}
