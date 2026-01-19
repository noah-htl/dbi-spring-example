package at.nopro.secondhandgeschaeft.article;

import at.nopro.secondhandgeschaeft.list.ArticleListRepository;
import jakarta.annotation.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class ArticleService {
    @Autowired
    private ArticleRepository articleRepository;
    @Autowired
    private ArticleListRepository articleListRepository;

    public @Nullable Article getArticleById(long id) {
        return articleRepository.findById(id).orElse(null);
    }

    public List<Article> getArticleFromList(long id) {
        return articleRepository.findAllByArticleList_Id(id);
    }

    public Article createArticle(CreateArticleDTO articleDTO) {
        return articleRepository.save(new Article(
                articleListRepository.findById(articleDTO.getArticleList()).get(),
                articleDTO.getName(),
                articleDTO.getAmount(),
                articleDTO.getPrice()
        ));
    }
}
