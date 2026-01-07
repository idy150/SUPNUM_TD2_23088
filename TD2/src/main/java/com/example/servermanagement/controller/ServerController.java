package com.example.servermanagement.controller;

import com.example.servermanagement.model.Server;
import com.example.servermanagement.service.ServerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/servers")
public class ServerController {
    @Autowired
    private ServerService serverService;

    @PostMapping
    public ResponseEntity<Server> createServer(@RequestBody Server server) {
        return ResponseEntity.ok(serverService.createServer(server));
    }

    @GetMapping
    public ResponseEntity<List<Server>> listServers() {
        return ResponseEntity.ok(serverService.listServers());
    }

    @PutMapping("/{id}/rename")
    public ResponseEntity<Server> renameServer(@PathVariable Long id, @RequestParam String name) {
        return ResponseEntity.ok(serverService.renameServer(id, name));
    }

    @GetMapping("/{id}/status")
    public ResponseEntity<Boolean> getServerStatus(@PathVariable Long id) {
        return ResponseEntity.ok(serverService.getServerStatus(id));
    }

    @PutMapping("/{id}/start")
    public ResponseEntity<Server> startServer(@PathVariable Long id) {
        return ResponseEntity.ok(serverService.startServer(id));
    }

    @PutMapping("/{id}/stop")
    public ResponseEntity<Server> stopServer(@PathVariable Long id) {
        return ResponseEntity.ok(serverService.stopServer(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteServer(@PathVariable Long id) {
        serverService.deleteServer(id);
        return ResponseEntity.noContent().build();
    }
}