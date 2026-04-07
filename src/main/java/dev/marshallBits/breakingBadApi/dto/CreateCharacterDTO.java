package dev.marshallBits.breakingBadApi.dto;

import dev.marshallBits.breakingBadApi.models.CharacterStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class CreateCharacterDTO {

    @NotBlank
    @Size(max = 100)
    private String name;

    @NotBlank
    @Size(max = 200)
    private String occupation;

    @NotNull
    private CharacterStatus status;

    private String nickname;

    public CreateCharacterDTO() {}

    public CreateCharacterDTO(String name, String occupation, CharacterStatus status, String nickname) {
        this.name = name;
        this.occupation = occupation;
        this.status = status;
        this.nickname = nickname;
    }


    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getOccupation() { return occupation; }
    public void setOccupation(String occupation) { this.occupation = occupation; }

    public CharacterStatus getStatus() { return status; }
    public void setStatus(CharacterStatus status) { this.status = status; }

    public String getNickname() { return nickname; }
    public void setNickname(String nickname) { this.nickname = nickname; }
}
