package com.focaAI.learningService.domain.dto;


import java.util.List;

public class AssistantRequestDTO {

    public record RequestBody(List<Content> contents){}
    public record Content(List<Part> parts) {}
    public record Part (String text){}

}
