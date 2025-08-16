package gestion_academico.demo;

import org.modelmapper.ModelMapper;
import org.modelmapper.config.Configuration; // Importación necesaria
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class GestionAcademicoApplication {
    public static void main(String[] args) {
        SpringApplication.run(GestionAcademicoApplication.class, args);
    }

    @Bean
    public ModelMapper modelMapper() {
        ModelMapper modelMapper = new ModelMapper();
        
        // Configuración adicional
        modelMapper.getConfiguration()
            .setFieldMatchingEnabled(true)
            .setFieldAccessLevel(Configuration.AccessLevel.PRIVATE); // Mayúscula en Configuration
        
        return modelMapper;
    }
}