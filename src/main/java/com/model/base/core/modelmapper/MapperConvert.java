package com.model.base.core.modelmapper;

import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@AllArgsConstructor
public class MapperConvert {

    ModelMapper modelMapper;

    public <D, E> D entidadeToDto(E entidade, Class<D> dto) {
        return modelMapper.map(entidade, dto);
    }

    public <E, D> E dtoToentidade(D dto, Class<E> entidade) {
        return modelMapper.map(dto, entidade);
    }

    public <D, E> void copy(D dto, E entidade) {
        modelMapper.map(dto, entidade);
    }

    public <D, E> List<D> colectionDto(List<E> listEntities, Class<D> dtoClass ){
        return listEntities.stream().map(l -> entidadeToDto(l, dtoClass)).toList();
    }

    public <E, D> List<E> colectionEntity(List<D> listDtos, Class<E> entityClass) {
        return listDtos.stream().map(l -> dtoToentidade(l, entityClass)).toList();
    }

    public <D, E> Page<D> colectionPageDto(Page<E> entities, Class<D> dtoClass ){
        return entities.map(o -> modelMapper.map(o, dtoClass));
    }

    public <E, D> Page<E> colectionPageEntity(Page<D> classDto, Class<E> entityClass ){
        return classDto.map(o -> modelMapper.map(o, entityClass));
    }
}
