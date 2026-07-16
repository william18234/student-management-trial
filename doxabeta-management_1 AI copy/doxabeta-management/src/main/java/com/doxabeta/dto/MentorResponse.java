package com.doxabeta.dto;

import com.doxabeta.entity.Mentor;

public record MentorResponse(
        Long id,
        String code,
        String name,
        String email
) {
    public static MentorResponse from(Mentor m) {
        return new MentorResponse(m.getId(), m.getCode(), m.getName(), m.getEmail());
    }
}
