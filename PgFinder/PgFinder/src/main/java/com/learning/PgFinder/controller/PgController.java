package com.learning.PgFinder.controller;

import com.learning.PgFinder.DTO.PgDto;
import com.learning.PgFinder.service.PgService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/pg")
@AllArgsConstructor
public class PgController {

    private final PgService pgService;

    @GetMapping
    public ResponseEntity<List<PgDto>> getAllPg(){
        return ResponseEntity.ok(pgService.getAllPg());
    }

    @PostMapping
    public ResponseEntity<PgDto> createNewPg(@RequestBody PgDto pgDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(pgService.createNewPg(pgDto));
    }

}
