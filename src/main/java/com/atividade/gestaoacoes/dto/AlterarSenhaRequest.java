package com.atividade.gestaoacoes.dto; import jakarta.validation.constraints.*; public record AlterarSenhaRequest(@NotBlank @Size(min=8,max=72) String password){}
