package com.klef.fsad.exam.controller;

import com.klef.fsad.exam.model.Transport;
import com.klef.fsad.exam.service.TransportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/transport")
public class TransportController {

    @Autowired
    private TransportService transportService;

    // Operation: Add Transport using POST request
    @PostMapping
    public ResponseEntity<?> addTransport(@RequestBody Transport transport) {
        try {
            Transport savedTransport = transportService.addTransport(transport);
            return new ResponseEntity<>(savedTransport, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Operation: Delete Transport using DELETE request
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTransport(@PathVariable("id") Long id) {
        try {
            transportService.deleteTransport(id);
            return new ResponseEntity<>("Transport deleted successfully", HttpStatus.OK);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            return new ResponseEntity<>("An error occurred while deleting transport", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
