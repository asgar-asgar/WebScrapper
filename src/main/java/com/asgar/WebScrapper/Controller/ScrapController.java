package com.asgar.WebScrapper.Controller;

import com.asgar.WebScrapper.Model.Scrap;
import com.asgar.WebScrapper.Service.ScrapService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
public class ScrapController {

    @Autowired
    private ScrapService scrapService;

    @GetMapping("api/scrape")
    public Scrap scrapController(@RequestParam String url) throws IOException {
        return scrapService.webScrap(url);
    }
}
