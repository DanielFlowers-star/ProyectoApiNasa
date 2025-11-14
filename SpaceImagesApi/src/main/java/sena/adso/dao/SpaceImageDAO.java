
package sena.adso.dao;

import java.util.List;
import sena.adso.model.SpaceImageRecord;

public interface SpaceImageDAO {
    List<SpaceImageRecord> getAll();
    SpaceImageRecord getById(int id);
    boolean create(SpaceImageRecord e);
    boolean update(SpaceImageRecord e);
    boolean delete(int id);
    List<SpaceImageRecord> search(String query);
}
