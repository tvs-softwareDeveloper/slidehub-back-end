package interceptor;

import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.struts2.ActionInvocation;
import org.apache.struts2.interceptor.AbstractInterceptor;

import persistence.factories.DAOFactories;
import persistence.factories.DAOFactory;
import persistence.util.HibernateSessionManager;
import service.UserService;

public class HibernateInterceptor extends AbstractInterceptor {
    private static final long serialVersionUID = 1L;
    private static final Logger logger = LogManager.getLogger(HibernateInterceptor.class);

    @Override
    public void init() {
        DAOFactory.setFactory(DAOFactories.HIBERNATE.getFactory());
        super.init();
    }

    @Override
    public void destroy() {
        DAOFactory.setFactory(null);
        super.destroy();
    }

    @Override
    public String intercept(ActionInvocation invocation) throws Exception {
        var transaction = HibernateSessionManager.getSessionFactory().getCurrentSession().beginTransaction();
        String result;

        try {
            Map<String, Object> sessionMap = invocation.getInvocationContext().getSession();
            result = invocation.invoke();
            transaction.commit();
        } catch (Exception e) {
            logger.error("Error saving", e);
            transaction.rollback();
            result = "error";

        } finally {
            UserService.currentUserThreadLocal.remove();
        }
        return result;
    }
}
