package com.daw.parcelas;

import com.daw.parcelas.model.Lectura;
import com.daw.parcelas.model.Sensor;
import com.daw.parcelas.model.TipoSensor;
import com.daw.parcelas.repository.LecturaRepository;
import com.daw.parcelas.repository.SensorRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
@Component
public class GeneradorLecturas implements CommandLineRunner {

    private final LecturaRepository lecturaRepository;
    private final SensorRepository sensorRepository;

    public GeneradorLecturas(LecturaRepository lecturaRepository,
                             SensorRepository sensorRepository) {
        this.lecturaRepository = lecturaRepository;
        this.sensorRepository = sensorRepository;
    }

    @Override
    public void run(String... args) {

        if (lecturaRepository.count() > 0) {
            return;
        }

        List<Sensor> sensores = sensorRepository.findAll();

        if (sensores.size() < 3) {
            throw new IllegalStateException(
                    "Se necesitan al menos 3 sensores para generar las lecturas."
            );
        }
        Sensor primero = sensores.get(0);
        Sensor segundo = null;

        for (Sensor sensor : sensores) {
            if (sensor.getTipo() != primero.getTipo()) {
                segundo = sensor;
                break;
            }
        }

        if (segundo == null) {
            throw new IllegalStateException(
                    "Se necesitan sensores de al menos 2 tipos distintos."
            );
        }

        Sensor tercero = null;
        for (Sensor sensor : sensores) {
            if (sensor != primero && sensor != segundo) {
                tercero = sensor;
                break;
            }
        }

        if (tercero == null) {
            throw new IllegalStateException(
                    "Se necesitan al menos 3 sensores."
            );
        }

        List<Sensor> sensoresGeneracion = List.of(primero, segundo, tercero);
        List<Lectura> lecturas = new ArrayList<>();
        LocalDateTime fechaBase = LocalDateTime.of(2026, 10, 1, 0, 0);

        int LecturasPorSensor = 1000 / sensoresGeneracion.size();
        int LecturasRestantes = 1000 % sensoresGeneracion.size();

        for (int i = 0; i < sensoresGeneracion.size(); i++) {
            Sensor sensor = sensoresGeneracion.get(i);

            int cantidad = LecturasPorSensor;

            if (i < LecturasRestantes) {
                cantidad++;
            }

            for (int j = 0; j < cantidad; j++) {
                double valor = switch (sensor.getTipo()) {
                    case HUMEDAD -> 32;
                    case TEMPERATURA -> 20;
                    case PH -> 6.5;
                    case AGUA -> 1.2;
                    case LUZ -> 10000;
                    case CONDUCTIVIDAD -> 0.8;
                };

                if (i == 0 && j == 0) {
                    valor = switch (sensor.getTipo()) {
                        case HUMEDAD -> 99;
                        case TEMPERATURA -> 50;
                        case PH -> 4;
                        case AGUA -> 5;
                        case LUZ -> 100000.0;
                        case CONDUCTIVIDAD -> 7;
                    };
                }

                LocalDateTime fechaHora = fechaBase.plusHours(j);
                lecturas.add(new Lectura(null, fechaHora, valor, sensor));
            }
        }

        lecturaRepository.saveAll(lecturas);
    }
}