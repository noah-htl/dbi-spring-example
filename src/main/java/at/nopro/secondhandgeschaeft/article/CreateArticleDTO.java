package at.nopro.secondhandgeschaeft.article;

public class CreateArticleDTO {
    private String name;
    private int amount;
    private int price;
    private long articleList;

    public CreateArticleDTO(String name, int amount, int price, long articleList) {
        this.name = name;
        this.amount = amount;
        this.price = price;
        this.articleList = articleList;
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

    public long getArticleList() {
        return articleList;
    }
}
