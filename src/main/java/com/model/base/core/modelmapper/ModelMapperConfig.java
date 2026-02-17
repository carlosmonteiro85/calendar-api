package com.model.base.core.modelmapper;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.ParseException;

import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mapping.MappingException;

@Configuration
public class ModelMapperConfig {

    @Bean
    public ModelMapper modelMapper() {
        ModelMapper modelMapper = new ModelMapper();
        modelMapper.getConfiguration()
                .setMatchingStrategy(MatchingStrategies.STRICT)
                .setSkipNullEnabled(false);

        // Configuração para converter de String para BigDecimal
        modelMapper.createTypeMap(String.class, BigDecimal.class)
                .setConverter(context -> {
                    String formattedValue = context.getSource().replace(",", "");
                    try {
                        DecimalFormat decimalFormat = new DecimalFormat();
                        decimalFormat.setParseBigDecimal(true);
                        return (BigDecimal) decimalFormat.parse(formattedValue);
                    } catch (ParseException e) {
                        throw new MappingException("O valor informado: " + context.getSource() + " não possui um formato válido.");
                    }
                });

        return modelMapper;
    }
}
