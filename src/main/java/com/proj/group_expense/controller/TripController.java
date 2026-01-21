package com.proj.group_expense.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.proj.group_expense.entity.Person;
import com.proj.group_expense.entity.Trip;
import com.proj.group_expense.service.TripService;


@RestController
@RequestMapping("/api/trip")
public class TripController {

    
    @Autowired
    private TripService tripService;
    
    @PostMapping("/add-trip")
    public ResponseEntity<Trip> createTrip(@RequestBody Trip trip){
    	Trip savedTrip=tripService.createTrip(trip);
    	return ResponseEntity.ok(savedTrip);
    }
    
    @GetMapping("/{tripId}")
    public ResponseEntity<Trip> getTrip(@PathVariable String tripId){
    	Trip savedTrip=tripService.getTrip(tripId);
    	return ResponseEntity.ok(savedTrip);
    }
    @GetMapping("/")
    public ResponseEntity<List<Trip>> getAllTrips() {
        List<Trip> trips = tripService.getAllTrips();
        return ResponseEntity.ok(trips);
    }


    @DeleteMapping("/{tripId}")
    public ResponseEntity<String> deleteTrip(@PathVariable String tripId){
    	tripService.deleteTrip(tripId);
    	return new ResponseEntity<>("Deleted",HttpStatus.OK);
    }
    
    @PostMapping("/{tripId}/add-person")
    public ResponseEntity<Trip> addPerson(@PathVariable String tripId,@RequestBody Person person){
    	Trip savedTrip=tripService.addPerson(person, tripId);
		return ResponseEntity.ok(savedTrip);
    }
    @DeleteMapping("/{tripId}/delete-person")
    public ResponseEntity<String> deletePerson(@PathVariable String tripId,@RequestBody Person person){
    	tripService.deletePerson(person,tripId);
    	return new ResponseEntity<>("Deleted",HttpStatus.OK);
    }
    @GetMapping("/search")
    public ResponseEntity<List<Trip>> searchTrips(@RequestParam String query) {
        List<Trip> trips = tripService.searchTrips(query);
        return ResponseEntity.ok(trips);
    }
    
}
