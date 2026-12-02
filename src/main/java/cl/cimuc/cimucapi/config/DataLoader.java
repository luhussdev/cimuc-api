package cl.cimuc.cimucapi.config;

import cl.cimuc.cimucapi.model.Proyecto;
import cl.cimuc.cimucapi.repository.ProyectoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner cargarDatosIniciales(ProyectoRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                repository.save(new Proyecto(
                        "Edificación en Altura con Madera Contralaminada (CLT)",
                        "Construcción Industrializada",
                        "Desarrollo de sistemas estructurales híbridos en madera masiva para edificios residenciales de hasta 12 pisos en zona sísmica.",
                        "Dr. Juan José Ugarte",
                        "En ejecución",
                        "ANID / Fondef"
                ));
                repository.save(new Proyecto(
                        "Actualización Normativa Sísmica NCh1198",
                        "Normativa y Estructuras",
                        "Ensayos experimentales de uniones metálicas y muros de corte en madera estructural para actualización del código sísmico chileno.",
                        "Dra. Paula Martínez",
                        "En ejecución",
                        "Minvu / Ditec"
                ));
                repository.save(new Proyecto(
                        "Desempeño Térmico y Acústico de Envolventes de Madera",
                        "Sustentabilidad y Energía",
                        "Evaluación higrotérmica de paneles prefabricados de madera de pino radiata para vivienda social sustentable.",
                        "Ing. Carlos Rozas",
                        "Finalizado",
                        "CORFO Innova"
                ));
            }
        };
    }
}
