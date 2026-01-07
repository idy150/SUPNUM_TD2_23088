package com.example.servermanagement.service;

import com.example.servermanagement.model.Server;
import com.example.servermanagement.repository.ServerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServerService {
    @Autowired
    private ServerRepository serverRepository;

    public Server createServer(Server server) {
        return serverRepository.save(server);
    }

    public List<Server> listServers() {
        return serverRepository.findAll();
    }

    public Server renameServer(Long id, String newName) {
        Server server = serverRepository.findById(id).orElseThrow();
        server.setName(newName);
        return serverRepository.save(server);
    }

    public Boolean getServerStatus(Long id) {
        return serverRepository.findById(id)
            .orElseThrow()
            .getStatus();
    }

    public Server startServer(Long id) {
        Server server = serverRepository.findById(id).orElseThrow();
        server.setStatus(true);
        return serverRepository.save(server);
    }

    public Server stopServer(Long id) {
        Server server = serverRepository.findById(id).orElseThrow();
        server.setStatus(false);
        return serverRepository.save(server);
    }

    public void deleteServer(Long id) {
        Server server = serverRepository.findById(id).orElseThrow();
        if (server.getStatus()) {
            throw new RuntimeException("Cannot delete a running server");
        }
        serverRepository.deleteById(id);
    }
}