package dao;

import entities.Category;
import java.util.List;

public interface ICategoryDao {
    void save(Category category);
    List<Category> getAll();
}
