package at.nopro.secondhandgeschaeft.article;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController()
public class ArticleController {
    @Autowired
    private ArticleService articleService;

    @GetMapping("/article/list/{id}")
    public List<Article> getArticleFromList(@RequestParam("id") long id) {
        return articleService.getArticleFromList(id);
    }

    @GetMapping("/article/{id}")
    public Article getArticle(@RequestParam("id") long id) {
        return articleService.getArticleById(id);
    }

    @PostMapping("/article")
    public Article createArticle(@RequestBody CreateArticleDTO articleDTO) {
        return articleService.createArticle(articleDTO);
    }
}
