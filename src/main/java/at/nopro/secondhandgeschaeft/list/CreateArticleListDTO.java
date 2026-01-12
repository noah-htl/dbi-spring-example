package at.nopro.secondhandgeschaeft.list;

public class CreateArticleListDTO {
    private final String nickname;
    private final long ownerId;

    public CreateArticleListDTO(String nickname, long ownerId) {
        this.nickname = nickname;
        this.ownerId = ownerId;
    }

    public String getNickname() {
        return nickname;
    }

    public long getOwnerId() {
        return ownerId;
    }
}
