package com.example.pdfcheck.security;

import jakarta.servlet.*;

import jakarta.servlet.http.*;

import org.springframework.stereotype.Component;

import java.io.IOException;

@Component

public class JwtFilter
implements Filter{

private final JwtService jwt;

public JwtFilter(
JwtService jwt
){
this.jwt=jwt;
}

@Override

public void doFilter(

ServletRequest req,

ServletResponse res,

FilterChain chain

)

throws IOException,
ServletException{

HttpServletRequest r=
(HttpServletRequest)req;

String h=
r.getHeader(
"Authorization"
);

if(

r.getRequestURI()
.startsWith(
"/api"
)

){

if(

h==null||

!h.startsWith(
"Bearer "
)

){

((HttpServletResponse)res)

.sendError(
401
);

return;

}

jwt.extract(
h.substring(
7
)
);

}

chain.doFilter(
req,
res
);

}

}