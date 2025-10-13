package com.duoc.banco_xyz.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {

    private static final Logger LOGGER = LoggerFactory.getLogger(KafkaConsumerService.class);

    @KafkaListener(topics = "transacciones-topic", groupId = "banco_xyz_group")
    public void consumirMensaje(String mensaje) {
        LOGGER.info(String.format("Mensaje recibido desde Kafka -> %s", mensaje));
        // Aquí podrías añadir la lógica para procesar la transacción,
        // por ejemplo, guardarla en la base de datos.
    }
}
