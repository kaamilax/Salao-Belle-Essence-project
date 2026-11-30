package com.BelleEssence.API_BE.controller;

import com.BelleEssence.API_BE.dto.CadastroRequestDTO;
import com.BelleEssence.API_BE.dto.LoginRequestDTO;
import com.BelleEssence.API_BE.dto.LoginResponseDTO;
import com.BelleEssence.API_BE.dto.UsuarioResponseDTO;
import com.BelleEssence.API_BE.service.AdminService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/admins")
@CrossOrigin(origins = "*")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService){
        this.adminService = adminService;
    }

    @PostMapping("/cadastro")
    public ResponseEntity<LoginResponseDTO> cadastrar(@RequestBody CadastroRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(adminService.cadastrar(dto));
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO dto){
        return ResponseEntity.ok(adminService.login(dto));
    }

    @GetMapping
    public ResponseEntity<List<UsuarioResponseDTO>> listarTodos(){
        return ResponseEntity.ok(adminService.listarTodosEspecialistas());
    }
}
