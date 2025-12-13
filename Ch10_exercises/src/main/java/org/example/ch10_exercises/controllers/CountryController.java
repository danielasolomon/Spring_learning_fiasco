package org.example.ch10_exercises.controllers;

import org.example.ch10_exercises.model.Country;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
public class CountryController {
    @GetMapping("/france")
    public ResponseEntity<Country> france() {
        Country c = Country.of("FRANCE", 67);
        return ResponseEntity
                .status(HttpStatus.ACCEPTED)
                .header("continent","Europe")
                .header("capital","Paris")
                .header("favorite_food", "cheese and wine")
                .body(c);
    }
    //public Country france() {
    //    Country c = Country.of("FRANCE", 67);
    //    return c;
    //}

    @GetMapping("/all")
    public List<Country> countries() {
        Country c1 = Country.of("FRANCE", 67);
        Country c2 = Country.of("SPAIN", 47);

        return List.of(c1, c2);
    }
}
