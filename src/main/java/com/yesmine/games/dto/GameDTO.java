package com.yesmine.games.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.yesmine.games.model.Type;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GameDTO {
    private Long idGame;

    @NotNull
    @Size(min = 3, max = 30, message = "Le nom doit contenir entre 3 et 30 caractères")
    private String nomGame;

    @Min(value = 0)
    @NotNull(message = "Le prix ne peut pas être vide")
    private Double prixGame;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @PastOrPresent(message = "La date ne peut pas être dans le futur")
    private Date dateCreation;

    private Type type;
}
