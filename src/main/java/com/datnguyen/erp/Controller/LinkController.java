package com.datnguyen.erp.Controller;

import com.datnguyen.erp.DTO.CreateLink;
import com.datnguyen.erp.Entity.Link;
import com.datnguyen.erp.Service.LinkService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/link")
@AllArgsConstructor
public class LinkController {
    private final LinkService linkService;

    @GetMapping("/getall")
    public ResponseEntity<List<Link>> getAll() {
        List<Link> links = linkService.getAllLink();
        if (links.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(links);
    }

    @GetMapping("/getone/{email}")
    public ResponseEntity<Link> getOne(@PathVariable String email) {
        return linkService.getLinkByEmail(email)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/create")
    public ResponseEntity<String> create(@Valid @RequestBody CreateLink createLink) {
        boolean success = linkService.addLink(createLink);
        if (success) {
            return ResponseEntity.ok("Link created successfully");
        } else {
            return ResponseEntity.badRequest().body("Email already exists");
        }
    }

    @DeleteMapping("/remove/{email}")
    public ResponseEntity<String> remove(@Valid @PathVariable String email) {
        boolean success = linkService.removeLinkByEmail(email);
        if (success) {
            return ResponseEntity.ok("Link removed successfully");
        }
        return ResponseEntity.badRequest().body("Email already exists");
    }
}
