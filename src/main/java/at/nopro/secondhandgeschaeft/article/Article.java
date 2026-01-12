package at.nopro.secondhandgeschaeft.article;

import at.nopro.secondhandgeschaeft.list.ArticleList;
import at.nopro.secondhandgeschaeft.user.User;
import jakarta.persistence.*;

@Entity
public class Article {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @ManyToOne
    @JoinColumn()
    private ArticleList articleList;

    private String name;
    private int amount;
    private int price;

    public Article() {}

    public Article(ArticleList articleList, String name, int amount, int price) {
        this.articleList = articleList;
        this.name = name;
        this.amount = amount;
        this.price = price;
    }

    public Long getId() {
        return id;
    }

    public ArticleList getArticleList() {
        return articleList;
    }

    public String getName() {
        return name;
    }

    public int getAmount() {
        return amount;
    }

    public int getPrice() {
        return price;
    }
}
