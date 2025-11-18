package com.learning.PgFinder.service;

import com.learning.PgFinder.DTO.PgDto;
import com.learning.PgFinder.entity.Pg;
import com.learning.PgFinder.repository.PgRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PgService {

    private final ModelMapper modelMapper;
    private final PgRepository pgRepository;


    public List<PgDto> getAllPg() {
        return pgRepository.findAll()
                .stream()
                .map(pg -> modelMapper.map(pg, PgDto.class))
                .toList();
    }

    public PgDto createNewPg(PgDto pgDto) {
        Pg newPg = modelMapper.map(pgDto, Pg.class);
        Pg pg = pgRepository.save(newPg);
        return modelMapper.map(pg, PgDto.class);
    }

}
