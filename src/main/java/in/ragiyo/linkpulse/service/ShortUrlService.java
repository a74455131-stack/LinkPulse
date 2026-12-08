
package in.ragiyo.linkpulse.service;

import in.ragiyo.linkpulse.dto.CreateUrlRequest;
import in.ragiyo.linkpulse.entity.ShortUrl;
import in.ragiyo.linkpulse.repository.ShortUrlRepository;

import org.springframework.stereotype.Service;

@Service
public class ShortUrlService {

    private final ShortUrlRepository repository;

    public ShortUrlService(ShortUrlRepository repository) {
        this.repository = repository;
    }

    public ShortUrl createUrl(CreateUrlRequest request) {

        if (repository.findByShortCode(request.getShortCode()).isPresent()) {
            throw new IllegalArgumentException("Short code already exists");
        }

        ShortUrl url = new ShortUrl();

        url.setOriginalUrl(request.getOriginalUrl());
        url.setShortCode(request.getShortCode());

        return repository.save(url);
    }

    public ShortUrl getUrlById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("URL not found"));
    }
}
