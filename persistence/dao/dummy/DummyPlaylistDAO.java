package persistence.dao.dummy;

import domain.Playlist;
import persistence.interfaces.IPlaylistDAO;

public class DummyPlaylistDAO extends DummyGenericDAO<Playlist, Integer> implements IPlaylistDAO {
    public DummyPlaylistDAO() {
        super(Playlist::getId);
    }
}
