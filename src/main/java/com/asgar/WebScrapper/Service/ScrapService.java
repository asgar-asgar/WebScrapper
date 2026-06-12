package com.asgar.WebScrapper.Service;

import com.asgar.WebScrapper.Model.Scrap;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Service
public class ScrapService {

    public Scrap webScrap(String url) throws IOException {

        Scrap response = new Scrap();

        Document doc = Jsoup.connect(url).get();

        List<String> images = new ArrayList<>();
        List<String> videos = new ArrayList<>();
        List<String> links = new ArrayList<>();

        for(Element img: doc.select("img"))
        {
            String src = img.absUrl("src");
            if(!src.isEmpty())
            {
                images.add(src);
            }
        }

        for(Element vid: doc.select("video"))
        {
            String src = vid.absUrl("src");
            if(!src.isEmpty())
            {
                videos.add(src);
            }
        }


        for(Element link: doc.select("a[href]"))
        {
            String src = link.absUrl("href");
            if(!src.isEmpty())
            {
                links.add(src);
            }
        }

        response.setImages(images);
        response.setVideos(videos);
        response.setLinks(links);

        return response;

    }

}
