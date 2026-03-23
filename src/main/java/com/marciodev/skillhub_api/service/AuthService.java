package com.marciodev.skillhub_api.service;

import com.marciodev.skillhub_api.dto.JwtResponse;
import com.marciodev.skillhub_api.dto.LoginRequest;
import com.marciodev.skillhub_api.dto.RegisterRequest;
import com.marciodev.skillhub_api.entity.RefreshToken;
import com.marciodev.skillhub_api.entity.Usuario;
import com.marciodev.skillhub_api.repository.UsuarioRepository;
import com.marciodev.skillhub_api.security.CustomUserDetails;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final RefreshTokenService refreshTokenService;
    private final LoginHistoryService loginHistoryService;
    private final UsuarioRepository userRepository;
    private final PasswordEncoder passwordEncoder;


    public JwtResponse login(LoginRequest loginRequest) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.email(),
                        loginRequest.senha()));

        CustomUserDetails customUserDetails =
                (CustomUserDetails) authentication.getPrincipal();

        String acessoToken = jwtService.generateToken(customUserDetails);
        RefreshToken refreshToken = refreshTokenService.create(customUserDetails.getId());

        loginHistoryService.save(customUserDetails, acessoToken);

        return new JwtResponse(acessoToken, refreshToken.getToken());
    }

    public void register(RegisterRequest registerRequest) {
        if (userRepository.findByEmail(registerRequest.email()) != null) {
            throw new RuntimeException("Email ja cadastrado");
        }
        Usuario usuario = new Usuario();
        usuario.setNome(registerRequest.nome());
        usuario.setEmail(registerRequest.email());
        usuario.setSenha(passwordEncoder.encode(registerRequest.senha()));
        usuario.setAtivo(Boolean.TRUE);

        userRepository.save(usuario);
    }
 }
