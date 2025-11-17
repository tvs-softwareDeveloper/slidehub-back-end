package persistence.factories;

import persistence.interfaces.*;

public abstract class DAOFactory {
    private static DAOFactory factory;
    public static DAOFactory getFactory() {
        return factory;
    }
    public static void setFactory(Class<? extends DAOFactory> factory) {
        try {
            DAOFactory.factory = factory.getDeclaredConstructor().newInstance();
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Unable to create DAOFactory: " + factory);
        }
    }
    public abstract IScreenDAO getScreenDAO();
    public abstract IUserDAO getUserDAO();
    public abstract IEducationDAO getEducationDAO();
    public abstract ISlideDAO getSlideDAO();
    public abstract ISlideTextsDAO getSlideTextsDAO();
    public abstract IRaspberryDAO getRaspberryDAO();
    public abstract ISlideImagesDAO getSlideImagesDAO();
    public abstract IPlaylistDAO getPlaylistDAO();
    public abstract IBreakTimeDAO getBreakTimeDAO();
    public abstract IVacationDAO getVacationDAO();
}
