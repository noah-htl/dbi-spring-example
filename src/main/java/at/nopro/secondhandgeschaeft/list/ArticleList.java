package at.nopro.secondhandgeschaeft.list;

import at.nopro.secondhandgeschaeft.article.Article;
import at.nopro.secondhandgeschaeft.user.User;
import jakarta.persistence.*;

import java.util.Set;

@Entity
public class ArticleList {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @ManyToOne
    @JoinColumn()
    private User owner;

    private String nickname;

    @OneToMany(targetEntity = Article.class)
    @JoinColumn()
    private Set<Article> articles;

    public ArticleList(User owner, String nickname) {
        this.owner = owner;
        this.nickname = nickname;
    }


    public ArticleList() {

    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public User getOwner() {
        return owner;
    }

    public void setOwner(User owner) {
        this.owner = owner;
    }

    public Long getId() {
        return id;
    }

    public Set<Article> getArticles() {
        return articles;
    }
}
