package com.harshjyot.Hospital.Management.security;


import com.harshjyot.Hospital.Management.dto.LoginRequestDto;
import com.harshjyot.Hospital.Management.dto.LoginResponseDto;
import com.harshjyot.Hospital.Management.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final AuthUtil authUtil;

    public LoginResponseDto login(LoginRequestDto loginRequestDto)
    {
        Authentication authentication=authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequestDto.getUsername(), loginRequestDto.getPassword())
                );

        User user=(User) authentication.getPrincipal();
        String token= authUtil.generateAccessToken(user);

        return new LoginResponseDto(token, user.getId());
    }

}
