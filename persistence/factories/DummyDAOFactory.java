package persistence.factories;

import persistence.dao.dummy.*;
import persistence.interfaces.IVacationDAO;

public class DummyDAOFactory extends DAOFactory {
    private final DummyScreenDAO screenDAO;
    private final DummyEducationDAO educationDAO;
    private final DummyUserDAO userDAO;
    private final DummySlideDAO slideDAO;
    private final DummySlideTextsDAO slideTextsDAO;
    private final DummyRaspberryDAO raspberryDAO;
    private final DummySlideImagesDAO slideImagesDAO;
    private final DummyPlaylistDAO playlistDAO;
    private final DummyBreakTimeDAO breakTimeDAO;
    private final DummyVacationDAO vacationDAO;

    public DummyDAOFactory() {
        screenDAO = new DummyScreenDAO();
        educationDAO = new DummyEducationDAO();
        userDAO = new DummyUserDAO();
        slideDAO = new DummySlideDAO();
        slideTextsDAO = new DummySlideTextsDAO();
        raspberryDAO = new DummyRaspberryDAO();
        slideImagesDAO = new DummySlideImagesDAO();
        playlistDAO = new DummyPlaylistDAO();
        breakTimeDAO = new DummyBreakTimeDAO();
        vacationDAO = new DummyVacationDAO();
    }

    @Override
    public DummyScreenDAO getScreenDAO() {
        return screenDAO;
    }

    @Override
    public DummyEducationDAO getEducationDAO() {
        return educationDAO;
    }

    @Override
    public DummyUserDAO getUserDAO() {
        return userDAO;
    }

    @Override
    public DummySlideDAO getSlideDAO() {
        return slideDAO;
    }

    @Override
    public DummySlideTextsDAO getSlideTextsDAO() {
        return slideTextsDAO;
    }

    @Override
    public DummyRaspberryDAO getRaspberryDAO() {
        return raspberryDAO;
    }

    @Override
    public DummySlideImagesDAO getSlideImagesDAO() {
        return slideImagesDAO;
    }

    @Override
    public DummyPlaylistDAO getPlaylistDAO() {
        return playlistDAO;
    }

    @Override
    public DummyBreakTimeDAO getBreakTimeDAO() {
        return breakTimeDAO;
    }

    @Override
    public DummyVacationDAO getVacationDAO() {
        return vacationDAO;
    }
}
