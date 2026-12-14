package com.example.employeemanagement.exception;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import java.time.Instant;
import java.util.*;
import java.util.stream.Collectors;
@RestControllerAdvice
public class GlobalExceptionHandler {
 @ExceptionHandler(ResourceNotFoundException.class) public ResponseEntity<Map<String,Object>> notFound(ResourceNotFoundException e){return make(HttpStatus.NOT_FOUND,e.getMessage());}
 @ExceptionHandler(MethodArgumentNotValidException.class) public ResponseEntity<Map<String,Object>> invalid(MethodArgumentNotValidException e){
  String msg=e.getBindingResult().getFieldErrors().stream().map(x->x.getField()+": "+x.getDefaultMessage()).collect(Collectors.joining("; "));
  return make(HttpStatus.BAD_REQUEST,msg);
 }
 @ExceptionHandler(DataIntegrityViolationException.class) public ResponseEntity<Map<String,Object>> conflict(DataIntegrityViolationException e){return make(HttpStatus.CONFLICT,"A record with this unique value already exists.");}
 private ResponseEntity<Map<String,Object>> make(HttpStatus s,String msg){Map<String,Object> b=new LinkedHashMap<>();b.put("timestamp",Instant.now().toString());b.put("status",s.value());b.put("error",s.getReasonPhrase());b.put("message",msg);return ResponseEntity.status(s).body(b);}
}