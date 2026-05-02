package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Transport;

public interface TransportService {
    Transport addTransport(Transport transport);
    void deleteTransport(Long id);
}
