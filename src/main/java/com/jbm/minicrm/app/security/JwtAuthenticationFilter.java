package com.jbm.minicrm.app.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.jbm.minicrm.app.model.User;
import com.jbm.minicrm.app.repository.UserRepository;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import java.util.List;


import java.io.IOException;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {
	
	
	private final UserRepository userRepository;
	 private final JwtUtil jwtUtil;

	public JwtAuthenticationFilter(JwtUtil jwtUtil,
	                                UserRepository userRepository) {
	    this.jwtUtil = jwtUtil;
	    this.userRepository = userRepository;
	}
	


//    @Override
//    protected void doFilterInternal(HttpServletRequest request,
//                                    HttpServletResponse response,
//                                    FilterChain filterChain)
//            throws ServletException, IOException {
//
//        String authHeader = request.getHeader("Authorization");
//
//        if (authHeader != null && authHeader.startsWith("Bearer ")) {
//
//            String token = authHeader.substring(7);
//
//            if (jwtUtil.validateToken(token)) {
//
//                String email = jwtUtil.getEmailFromToken(token);
//
//                
//                
////                UsernamePasswordAuthenticationToken authentication =
////                        new UsernamePasswordAuthenticationToken(
////                                email,
////                                null,
////                                Collections.emptyList()
////                        );
////                
//                
//                
//                User user = userRepository.findByEmail(email).orElseThrow();
//
//                UsernamePasswordAuthenticationToken authentication =
//                        new UsernamePasswordAuthenticationToken(
//                                email,
//                                null,
//                                List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole().name()))
//                        );
//                
//                
//                
//                
//
//                authentication.setDetails(
//                        new WebAuthenticationDetailsSource()
//                                .buildDetails(request)
//                );
//
//                SecurityContextHolder.getContext()
//                        .setAuthentication(authentication);
//            }
//        }
//
//        filterChain.doFilter(request, response);
//    }
//}
	
	
	
	@Override
	protected void doFilterInternal(HttpServletRequest request,
	                                HttpServletResponse response,
	                                FilterChain filterChain)
	        throws ServletException, IOException {

	    String authHeader = request.getHeader("Authorization");

	    if (authHeader != null && authHeader.startsWith("Bearer ")) {

	        String token = authHeader.substring(7);

	        try {

	            if (jwtUtil.validateToken(token)) {

	                String email = jwtUtil.getEmailFromToken(token);

	                // 🔍 Load user from DB
	                User user = userRepository.findByEmail(email)
	                        .orElse(null);

	                if (user != null &&
	                        SecurityContextHolder.getContext().getAuthentication() == null) {

	                    // 🛡 Safe role handling
	                    String roleName = "USER"; // default role

	                    if (user.getRole() != null) {
	                        roleName = user.getRole().name();
	                    }

	                    List<SimpleGrantedAuthority> authorities =
	                            List.of(new SimpleGrantedAuthority("ROLE_" + roleName));

	                    UsernamePasswordAuthenticationToken authentication =
	                            new UsernamePasswordAuthenticationToken(
	                                    user.getEmail(),
	                                    null,
	                                    authorities
	                            );

	                    authentication.setDetails(
	                            new WebAuthenticationDetailsSource()
	                                    .buildDetails(request)
	                    );

	                    SecurityContextHolder.getContext()
	                            .setAuthentication(authentication);
	                }
	            }

	        } catch (Exception e) {
	            System.out.println("JWT error: " + e.getMessage());
	        }
	    }

	    filterChain.doFilter(request, response);
	}
}
	
	
	
	
	
	
	