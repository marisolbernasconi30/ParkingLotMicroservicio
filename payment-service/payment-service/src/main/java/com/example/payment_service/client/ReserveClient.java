package com.example.payment_service.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import com.example.payment_service.dto.ReserveDTO;

@Component
public class ReserveClient {
       
    private final RestClient restClient;

    public ReserveClient(RestClient.Builder builder,
                          @Value("${reserve.url}") String url) {
        this.restClient = builder.baseUrl(url).build();
    }

    /*
    reserve.url            +  uri             =  pedido final
http://localhost:8081      /reservas/{id}     http://localhost:8081/reservas/1
    
    */
    public ReserveDTO buscar(Long idReserve) {
        return restClient.get()
                .uri("/reserve/readId/{id}", idReserve)      
                .retrieve()
                .body(ReserveDTO.class);            
    }


}
