package com.example.reservation_service.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import com.example.reservation_service.dto.ClienteDTO;

/*
No tenés que crear un customerRepository
Un repository busca en tu base, y los clientes no están ahí.
Quien los busca es customerClient

customerClient es quien pregunta (el mensajero).
ClienteDTO es la respuesta (los datos de Ana).

*/


@Component
public class CustomerClient {

    private final RestClient restClient;

    public CustomerClient(RestClient.Builder builder,
                          @Value("${customer.url}") String url) {
        this.restClient = builder.baseUrl(url).build();
    }

    /*
    customer.url            +  uri             =  pedido final
http://localhost:8081      /clientes/{id}     http://localhost:8081/clientes/1
    
    */
    public ClienteDTO buscar(Long idCustomer) {
        return restClient.get()
                .uri("/clientes/{id}", idCustomer)      
                .retrieve()
                .body(ClienteDTO.class);            
    }

}