package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Transport;
import com.klef.fsad.exam.repository.TransportRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TransportServiceImpl implements TransportService {

    @Autowired
    private TransportRepository transportRepository;

    @Override
    public Transport addTransport(Transport transport) {
        if (transport.getTransportId() == null) {
            throw new IllegalArgumentException("Transport ID must be provided manually and must not be null");
        }
        return transportRepository.save(transport);
    }

    @Override
    public void deleteTransport(Long id) {
        if (!transportRepository.existsById(id)) {
            throw new IllegalArgumentException("Transport not found");
        }
        transportRepository.deleteById(id);
    }
}
