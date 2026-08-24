package com.hypa.backend.config
//
import jakarta.servlet.FilterChain
import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Component
import org.springframework.web.filter.OncePerRequestFilter

@Component
class RequestLoggingFilter : OncePerRequestFilter() {

    private val logger =
        LoggerFactory.getLogger(RequestLoggingFilter::class.java)

    override fun doFilterInternal(
        request: HttpServletRequest,
        response: HttpServletResponse,
        filterChain: FilterChain
    ) {

        logger.info(
            "REQUEST → {} {}",
            request.method,
            request.requestURI
        )

        logger.info(
            "Authorization header present: {}",
            !request.getHeader("Authorization").isNullOrBlank()
        )

        filterChain.doFilter(request, response)

        logger.info(
            "RESPONSE ← {} {} → HTTP {}",
            request.method,
            request.requestURI,
            response.status
        )
    }
}