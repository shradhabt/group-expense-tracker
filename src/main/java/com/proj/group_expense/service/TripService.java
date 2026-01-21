package com.proj.group_expense.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.proj.group_expense.entity.Person;
import com.proj.group_expense.entity.Trip;
import com.proj.group_expense.exception.ApplicationException;
import com.proj.group_expense.repository.TripRepository;


@Service
public class TripService {

	@Autowired
	TripRepository tripRepository;
	
	public Trip createTrip(Trip trip) {
		trip.setCreatedAt(LocalDateTime.now());
		return tripRepository.save(trip);
	}
	public List<Trip> getAllTrips() {
      	        return tripRepository.findAll();
    	}
	public void deleteTrip(String tripId) {
		Trip trip=tripRepository.findById(tripId).orElseThrow(()->new ApplicationException("Trip Not Found"));
		tripRepository.delete(trip);
	}
	
	public Trip getTrip(String tripId) {
		return tripRepository.findById(tripId).orElseThrow(()->new ApplicationException("Trip Not Found"));
	}
	
	public Trip addPerson(Person person,String tripId) {
		Trip trip=tripRepository.findById(tripId).orElseThrow(()->new ApplicationException("Trip Not Found"));
		if(trip.getPeople()==null) {
			trip.setPeople(new ArrayList<>());
		}
		Optional<Person> existing=trip.getPeople().stream().filter(p->p.getName().equals(person.getName())).findFirst();
		
		if(existing.isPresent()) {
			System.out.println("person aldready present");
			return null;
		}
		trip.getPeople().add(person);
		return tripRepository.save(trip);
	}
	
	public void deletePerson(Person person, String tripId) {
		String personName=person.getName().toString();
		Trip trip=tripRepository.findById(tripId).orElseThrow(()->new ApplicationException("Trip Not Found"));
		if(trip.getPeople()==null) {
			throw new RuntimeException("No people to delete.");
		}
		
		boolean removed=trip.getPeople().removeIf(p1->p1.getName().equalsIgnoreCase(personName));
		if(!removed) {
			 throw new RuntimeException("Person not found : " + personName);
		}
		tripRepository.save(trip);
	}
		public List<Trip> searchTrips(String query) {
			return tripRepository.findByTripNameContainingIgnoreCase(query);
		}

    
}
