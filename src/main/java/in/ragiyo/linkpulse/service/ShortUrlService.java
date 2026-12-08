
package in.ragiyo.linkpulse.service;

import in.ragiyo.linkpulse.dto.CreateUrlRequest;
import in.ragiyo.linkpulse.entity.ShortUrl;
import in.ragiyo.linkpulse.repository.ShortUrlRepository;

import org.springframework.stereotype.Service;

@Service
public class ShortUrlService {

    private final ShortUrlRepository repository;
    private final ShortCodeGenerator generator;

    public ShortUrlService(ShortUrlRepository repository,
                           ShortCodeGenerator generator) {
        this.repository = repository;
        this.generator = generator;
    }

    public ShortUrl createUrl(String OriginalUrl) {
        String shortCode;

        do {
            shortCode = generator.generateCode();

        } while (repository.existsByShortCode(shortCode));

        ShortUrl url = new ShortUrl();

        url.setOriginalUrl(OriginalUrl);
        url.setShortCode(shortCode);

        return repository.save(url);
    }

    public ShortUrl getUrlById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("URL not found"));
    }

   public String getOriginalUrl(String shortCode) {
       ShortUrl url = repository.findByShortCode(shortCode)
               .orElseThrow(() ->
                       new org.springframework.web.server.ResponseStatusException(
                               org.springframework.http.HttpStatus.NOT_FOUND,
                               "Short URL not found"
                       ));

       return url.getOriginalUrl();
   }
}
