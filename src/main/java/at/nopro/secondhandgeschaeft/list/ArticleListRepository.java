package at.nopro.secondhandgeschaeft.list;

import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface ArticleListRepository extends CrudRepository<ArticleList, Long> {
    List<ArticleList> getAllByOwnerIdEquals(Long ownerId);
}
