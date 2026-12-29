package com.example.reservation_service.dto;

/* 

customer-service responde con muchos campos (teléfono, patente, fechas...).
Reservas solo necesita saber quién es y si está activo.

customerClient es quien pregunta (el mensajero).
ClienteDTO es la respuesta (los datos de Ana).

*/
public  record ClienteDTO(Long idCustomer, String name, String lastname, boolean activo) {

}
