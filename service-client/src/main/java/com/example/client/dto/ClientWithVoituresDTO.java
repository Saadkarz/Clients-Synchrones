package com.example.client.dto;

import com.example.client.model.Client;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ClientWithVoituresDTO {
    private Client client;
    private List<VoitureDTO> voitures;
}
