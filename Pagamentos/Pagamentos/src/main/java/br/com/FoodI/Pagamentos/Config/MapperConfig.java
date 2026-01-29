package br.com.FoodI.Pagamentos.Config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MapperConfig {

    @Bean
    public ModelMapper ObterModelMapper(){
        return new ModelMapper();
    }
}
