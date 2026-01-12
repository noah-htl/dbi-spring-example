package at.nopro.secondhandgeschaeft.list;

import at.nopro.secondhandgeschaeft.article.Article;
import at.nopro.secondhandgeschaeft.article.ArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController()
public class ArticleListController {
    @Autowired
    private ArticleListService articleListService;

    @GetMapping("/list/user/{id}")
    public List<ArticleList> getArticleListForUser(@RequestParam("id") long id) {
        return articleListService.getArticleLists(id);
    }

    @GetMapping("/list/{id}")
    public ArticleList getArticleList(@RequestParam("id") long id) {
        return articleListService.getArticleList(id);
    }

    @PostMapping("/list")
    public ArticleList createArticleList(@RequestBody CreateArticleListDTO articleListDTO) {
        return articleListService.createArticleList(articleListDTO);
    }
}
