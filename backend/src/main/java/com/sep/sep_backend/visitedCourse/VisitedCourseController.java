package com.sep.sep_backend.visitedCourse;

import com.sep.sep_backend.visitedCourse.dto.SwitchCourseRequest;
import com.sep.sep_backend.visitedCourse.dto.VisitedCourseDto;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/profile/languages")
@CrossOrigin(origins = "http://localhost:4200")
public class VisitedCourseController {

    private final VisitedCourseService visitedCourseService;

    public VisitedCourseController(VisitedCourseService visitedCourseService) {
        this.visitedCourseService = visitedCourseService;
    }

    @GetMapping
    public List<VisitedCourseDto> getUserLanguages(HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("authUserId");
        if (userId == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Not logged in");
        }
        return visitedCourseService.getUserCourses(userId);
    }

    @PutMapping("/switch")
    public List<VisitedCourseDto> switchLanguage(@RequestBody SwitchCourseRequest switchRequest,
            HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("authUserId");
        if (userId == null) {
            // Fallback for testing with direct userId if authUserId is missing,
            // though user said "oldCourseId" which implies context.
            // I'll stick to authUserId as that's safe.
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Not logged in");
        }

        try {
            return visitedCourseService.switchCourse(
                    userId,
                    switchRequest.getFromCourseId(),
                    switchRequest.getToCourseId(),
                    switchRequest.isConfirmed());
        } catch (IllegalStateException e) {
            // Map specific messages to status codes
            if ("Confirmation required".equals(e.getMessage())) {
                throw new ResponseStatusException(HttpStatus.CONFLICT, e.getMessage());
            }
            throw new ResponseStatusException(HttpStatus.CONFLICT, e.getMessage());
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage());
        } catch (jakarta.persistence.EntityNotFoundException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
        }
    }

    @PostMapping
    public List<VisitedCourseDto> addLanguage(
            @RequestBody com.sep.sep_backend.visitedCourse.dto.AddCourseRequest addRequest,
            HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("authUserId");
        if (userId == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Not logged in");
        }

        try {
            return visitedCourseService.addCourse(userId, addRequest.getCourseId());
        } catch (IllegalStateException e) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, e.getMessage());
        } catch (jakarta.persistence.EntityNotFoundException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
        }
    }
}
