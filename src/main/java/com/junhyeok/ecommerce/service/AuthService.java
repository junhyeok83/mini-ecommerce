package com.junhyeok.ecommerce.service;

import com.junhyeok.ecommerce.dto.AuthDto;
import com.junhyeok.ecommerce.entity.Member;
import com.junhyeok.ecommerce.repository.MemberRepository;
import com.junhyeok.ecommerce.security.JwtProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AuthService {

    private final MemberRepository memberRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtProvider jwtProvider;

    @Transactional
    public AuthDto.TokenResponse signup(AuthDto.SignupRequest request) {
        if (memberRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("이미 사용 중인 이메일입니다.");
        }

        Member member = Member.builder()
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .name(request.getName())
                .role(Member.Role.USER)
                .build();

        memberRepository.save(member);

        String token = jwtProvider.createToken(member.getId(), member.getEmail(), member.getRole().name());
        return new AuthDto.TokenResponse(token);
    }

    public AuthDto.TokenResponse login(AuthDto.LoginRequest request) {
        Member member = memberRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new IllegalArgumentException("이메일 또는 비밀번호가 올바르지 않습니다."));

        if (!passwordEncoder.matches(request.getPassword(), member.getPassword())) {
            throw new IllegalArgumentException("이메일 또는 비밀번호가 올바르지 않습니다.");
        }

        String token = jwtProvider.createToken(member.getId(), member.getEmail(), member.getRole().name());
        return new AuthDto.TokenResponse(token);
    }
}
