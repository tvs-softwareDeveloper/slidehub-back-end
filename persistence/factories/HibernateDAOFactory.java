package persistence.factories;

import coupling.SlideImage;
import coupling.SlideTexts;
import domain.*;
import org.hibernate.Session;
import persistence.dao.*;
import persistence.dao.EducationDAO;
import persistence.dao.GenericDAO;
import persistence.dao.ScreenDAO;
import persistence.dao.UserDAO;
import persistence.interfaces.*;
import persistence.util.HibernateSessionManager;

public class HibernateDAOFactory extends DAOFactory{

    public HibernateDAOFactory() {
        // TODO Auto-generated constructor stub
    }

    protected Session getCurrentSession() {
        return HibernateSessionManager.getSessionFactory().getCurrentSession();
    }


    @Override
    public IScreenDAO getScreenDAO() {
        GenericDAO<Screen, Integer> dao = null;
        try {
            dao = ScreenDAO.class.newInstance();
            dao.setSession(getCurrentSession());
        } catch (InstantiationException | IllegalAccessException e) {
            e.printStackTrace();
        }
        return (IScreenDAO) dao;
    }

    @Override
    public IEducationDAO getEducationDAO() {
        GenericDAO<Education, Integer> dao = null;
        try {
            dao = EducationDAO.class.newInstance();
            dao.setSession(getCurrentSession());
        } catch (InstantiationException | IllegalAccessException e) {
            e.printStackTrace();
        }
        return (IEducationDAO) dao;
    }

    @Override
    public IUserDAO getUserDAO() {
        GenericDAO<User, Integer> dao = null;
        try {
            dao = UserDAO.class.newInstance();
            dao.setSession(getCurrentSession());
        } catch (InstantiationException | IllegalAccessException e) {
            e.printStackTrace();
        }
        return (IUserDAO) dao;
    }

    public ISlideDAO getSlideDAO() {
        GenericDAO<Slide, Integer> dao = null;
        try{        dao = SlideDAO.class.getDeclaredConstructor().newInstance();
            dao.setSession(getCurrentSession());    }
        catch (Exception e){
            e.printStackTrace();    }

        return (ISlideDAO) dao;}

    public ISlideTextsDAO getSlideTextsDAO() {
        GenericDAO<SlideTexts, Integer> dao = null;
        try{        dao = SlideTextsDAO.class.getDeclaredConstructor().newInstance();
            dao.setSession(getCurrentSession());    }
        catch (Exception e){
            e.printStackTrace();    }

        return (ISlideTextsDAO) dao;}

    public IRaspberryDAO getRaspberryDAO() {
        GenericDAO<Raspberry, Integer> dao = null;
        try{        dao = RaspberryDAO.class.getDeclaredConstructor().newInstance();
            dao.setSession(getCurrentSession());    }
        catch (Exception e){
            e.printStackTrace();    }

        return (IRaspberryDAO) dao;}

    public ISlideImagesDAO getSlideImagesDAO() {
        GenericDAO<SlideImage, Integer> dao = null;
        try{        dao = SlideImagesDAO.class.getDeclaredConstructor().newInstance();
            dao.setSession(getCurrentSession());
        }
        catch (Exception e){
            e.printStackTrace();
        }

        return (ISlideImagesDAO) dao;
    }

    public IPlaylistDAO getPlaylistDAO() {
        GenericDAO<Playlist, Integer> dao = null;
        try{        dao = PlaylistDAO.class.getDeclaredConstructor().newInstance();
            dao.setSession(getCurrentSession());
        }
        catch (Exception e){
            e.printStackTrace();
        }

        return (IPlaylistDAO) dao;
    }

    public IBreakTimeDAO getBreakTimeDAO(){
        GenericDAO<BreakTime, Integer> dao = null;
        try{
            dao = BreakTimeDAO.class.getDeclaredConstructor().newInstance();
            dao.setSession(getCurrentSession());
        } catch (Exception e) {
            e.printStackTrace();
        }
        return (IBreakTimeDAO) dao;
    }

    public IVacationDAO getVacationDAO() {
        GenericDAO<Vacation, Integer> dao = null;

        try {
            dao = VacationDAO.class.getDeclaredConstructor().newInstance();
            dao.setSession(getCurrentSession());
        } catch (Exception e) {
            e.printStackTrace();
        }

        return (IVacationDAO) dao;
    }
}
