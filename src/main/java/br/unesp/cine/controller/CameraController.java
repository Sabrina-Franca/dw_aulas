package br.unesp.cine.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import br.unesp.cine.model.Camera;
import br.unesp.cine.repository.CameraRepository;

@Controller("CameraController")
@RequestMapping(value="/camera")
public class CameraController {
    
    @Autowired
    private CameraRepository cameraRepository;

    @GetMapping(value = "/", produces = "application/json")
    public ResponseEntity getAll() {
        try {
            List<Camera> cameras = (List<Camera>) cameraRepository.findAll();
            return new ResponseEntity<>(cameras, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(new Error("Fail to find all cameras"), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping(value = "/{id}", produces = "application/json")
    public ResponseEntity<Camera> getOne(@PathVariable("id") Long id) {
        try {
            // Tenta buscar a câmera pelo ID usando o repositório
            Optional<Camera> camera_get = cameraRepository.findById(id);
            // Retorna a câmera encontrada com status HTTP 200 OK
            return new ResponseEntity<Camera>(camera_get.get(), HttpStatus.OK);
        } catch(Exception e) {
            // Em caso de erro, retorna um objeto de erro com status HTTP 500
            return new ResponseEntity(new Error("Fail to find all cameras"), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    @PutMapping(value = "/update", produces = "application/json")
    // Método para atualizar uma câmera existente
    public ResponseEntity update(@RequestBody Camera camera) {

        // Atualiza a lista de câmeras de cada usuário associado
        for (int pos = 0; pos < camera.getUsers().size(); pos++) {
            List<Camera> camera_aux = camera.getUsers().get(pos).getCameras(); // Pega a lista de câmeras do usuário
            camera_aux.add(camera); // Adiciona a câmera atual à lista
            camera.getUsers().get(pos).setCameras(camera_aux); // Atualiza a lista do usuário
        }

        try {
            // Salva (ou atualiza) a câmera no repositório
            Camera newCamera = (Camera) cameraRepository.save(camera);
            return new ResponseEntity<Camera>(newCamera, HttpStatus.OK); // Retorna a câmera atualizada com status 200
        } catch (Exception e) {
            System.out.println("Error at insert new camera: " + e); // Imprime erro no console
            return new ResponseEntity<>(new Error("Some error occurred when inserting the new camera"), HttpStatus.INTERNAL_SERVER_ERROR); // Retorna erro com status 500
        }
    }

    @DeleteMapping(value = "/{id}", produces = "application/json")
    // Método para deletar uma câmera pelo ID
    public ResponseEntity apagar(@PathVariable("id") Long id) {

        try {
            // Deleta a câmera pelo ID usando o repositório
            cameraRepository.deleteById(id);
            // Retorna status HTTP 200 OK com corpo vazio
            return new ResponseEntity<>("", HttpStatus.OK);
        } catch (Exception e) {
            // Em caso de erro, retorna um objeto de erro com status HTTP 500
            return new ResponseEntity<>(new Error("Error at deleting a camera: " + e), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @PostMapping(value = "/insert", produces = "application/json")
    public ResponseEntity insert(@RequestBody Camera camera) {

        for (int pos = 0; pos < camera.getUsers().size(); pos++) {
            List<Camera> camera_aux = camera.getUsers().get(pos).getCameras();
            camera_aux.add(camera);
            camera.getUsers().get(pos).setCameras(camera_aux);
        }

        try {
            Camera newCamera = (Camera) cameraRepository.save(camera);
            return new ResponseEntity<Camera>(newCamera, HttpStatus.OK);
        } catch (Exception e) {
            System.out.println("Error at insert new camera: " + e);
            return new ResponseEntity<>(new Error("Some error occurred when inserting the new camera"), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }  
    
}
