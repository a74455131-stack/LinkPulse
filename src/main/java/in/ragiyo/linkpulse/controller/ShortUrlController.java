
package in.ragiyo.linkpulse.controller;

import in.ragiyo.linkpulse.dto.CreateUrlRequest;
import in.ragiyo.linkpulse.entity.ShortUrl;
import in.ragiyo.linkpulse.service.ShortUrlService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/urls")
public class ShortUrlController {

    private final ShortUrlService service;

    public ShortUrlController(ShortUrlService service) {
        this.service = service;
    }

    // Create a URL
    @PostMapping
    public ResponseEntity<ShortUrl> createUrl(
            @Valid @RequestBody CreateUrlRequest request) {

        ShortUrl savedUrl = service.createUrl(request.getOriginalUrl());

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(savedUrl);
    }

    // Retrieve URL using ID
    @GetMapping("/{id}")
    public ResponseEntity<ShortUrl> getUrl(@PathVariable Long id) {

        ShortUrl url = service.getUrlById(id);

        return ResponseEntity.ok(url);
    }
}
