package com.ec.be.tool.base.controller;

import java.util.List;
import ec.com.bc.usuarios.service.IUserService;
import ec.com.bc.usuarios.vo.UserResponseVo;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import jakarta.validation.constraints.NotBlank;

/**
 * Controller for managing monitoring records for locations.
 *
 * @author Your Name
 * @version 1.0
 */
@Validated
@RestController
@RequestMapping("/api/v1/inet/user")
@Lazy
@Slf4j
@Tag(name = "Monitoring", description = "The Monitoring API")
public class UserController {

    @Autowired
    @Lazy
    private IUserService userService;

    @GetMapping("/{firstName}")
    public List<UserResponseVo> getUserService(@PathVariable @NotBlank String firstName) {
        return userService.getUserByFirstName(firstName);
    }

    @GetMapping("/all")
    public List<UserResponseVo> getAllUsers() {
        return userService.getAllUsers();
    }
}
