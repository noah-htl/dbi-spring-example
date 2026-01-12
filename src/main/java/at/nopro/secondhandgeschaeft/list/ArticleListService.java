package at.nopro.secondhandgeschaeft.list;

import at.nopro.secondhandgeschaeft.article.Article;
import at.nopro.secondhandgeschaeft.article.ArticleRepository;
import at.nopro.secondhandgeschaeft.user.UserRepository;
import jakarta.annotation.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;


@Service
public class ArticleListService {
    @Autowired
    private ArticleListRepository articleListRepository;

    @Autowired
    private UserRepository userRepository;

    public List<ArticleList> getArticleLists(long userID) {
        return articleListRepository.getAllByOwnerIdEquals(userID);
    }

    public @Nullable ArticleList getArticleList(long id) {
        return articleListRepository.findById(id).orElse(null);
    }

    public ArticleList createArticleList(CreateArticleListDTO articleListDTO) {
        ArticleList articleList = new ArticleList(
                userRepository.findById(articleListDTO.getOwnerId()).get(),
                articleListDTO.getNickname()
        );

        articleListRepository.save(articleList);

        return articleList;
    }
}
