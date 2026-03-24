package com.example.demo.mapper;

import org.mapstruct.Mapper;
import com.example.demo.dto.AcreditacionRequest;
import com.example.demo.entity.Acreditaciones;

@Mapper(componentModel = "spring")
public interface AcreditacionMapper {

public Acreditaciones toEntity(AcreditacionRequest request);
}