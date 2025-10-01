package com.merchant.delivery.web;

import com.merchant.delivery.exceptions.ErrorResponse;
import org.slf4j.MDC;
import org.springframework.core.MethodParameter;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
@Component
public class ResponseInterceptor implements ResponseBodyAdvice<Object> {

    private static final String[] INFRA_PATHS = {
        "/v3/api-docs", "/swagger-ui", "/swagger-ui.html", "/actuator"
    };

    @Override
    public boolean supports(@NonNull MethodParameter returnType, @NonNull Class converterType) {
        return true;
    }

    @Override
    public Object beforeBodyWrite(Object body,
                                  @NonNull MethodParameter returnType,
                                  @NonNull MediaType selectedContentType,
                                  @NonNull Class selectedConverterType,
                                  @NonNull ServerHttpRequest request,
                                  @NonNull ServerHttpResponse response) {
        String path = request.getURI().getPath();

        if (!MediaType.APPLICATION_JSON.includes(selectedContentType) || isInfraPath(path)) {
            return body;
        }

        if (body instanceof ErrorResponse) {
            return body;
        }

        if (body instanceof ResponseEntity<?> entity) {
            Object entityBody = entity.getBody();
            HttpStatusCode status = entity.getStatusCode();
            if (status.isError() || entityBody == null) {
                return entity;
            }
            Object wrapped = wrap(entityBody, path);
            return new ResponseEntity<>(wrapped, new HttpHeaders(), status);
        }

        if (body == null) return null;

        return wrap(body, path);
    }

    private boolean isInfraPath(String path) {
        for (String p : INFRA_PATHS) {
            if (path.startsWith(p)) return true;
        }
        return false;
    }

    private Map<String, Object> wrap(Object data, String path) {
        String traceId = MDC.get("traceId");
        Map<String, Object> map = new HashMap<>();
        map.put("success", true);
        map.put("data", data);
        map.put("timestamp", System.currentTimeMillis());
        map.put("path", path);
        map.put("traceId", traceId == null ? "" : traceId);
        return map;
    }
}
