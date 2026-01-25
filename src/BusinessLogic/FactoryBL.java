package BusinessLogic;

import java.util.List;

import BusinessLogic.Entities.CheckInServiceimp;
import BusinessLogic.Interfaces.ICheckInService;
import DataAccess.DAOs.AsientoDAO;
import DataAccess.DAOs.RFIDDAO;
import DataAccess.DAOs.ReservaDAO;
import DataAccess.DAOs.VueloDAO;
import DataAccess.Helpers.DataHelperSQLiteDAO;
import DataAccess.Interfaces.IDAO;
import Infrastructure.AppException;

public class FactoryBL<T>  {
    private final IDAO<T> oDAO;

    public FactoryBL(Class<? extends IDAO<T>> classDAO) {
        try {
            this.oDAO = classDAO.getDeclaredConstructor().newInstance();
        } catch (Exception e) {
            AppException er = new AppException("Error al instanciar classDAO<T>", e, getClass(), "FactoryBL(...)");
            throw new RuntimeException(er);
        }
    }

    private final DataHelperSQLiteDAO T;
    public FactoryBL(DataHelperSQLiteDAO T) { this.T = T; }

    public CheckInServiceimp createCheckInService() {
        ReservaDAO reservaDAO = new ReservaSQLiteDAO(T);
        VueloDAO vueloDAO = new VueloSQLiteDAO(T);
        RFIDDAO rfidDAO = new RFIDSQLiteDAO(T);
        AsientoDAO asientoDAO = new AsientoSQLiteDAO(T);
        return new ICheckInService(rfidDAO, reservaDAO, vueloDAO, asientoDAO, T);
    }




    // Constructor que usa un Supplier para crear la instancia de T
    // public FactoryBL(Supplier<IDAO<T>> supplier) {
    //     this.oDAO = supplier.get(); 
    // }
 
    public List<T> getAll() throws AppException {
         return oDAO.readAll();
    }

    public T getBy(Integer id) throws AppException {
        return oDAO.readBy(id);
    }

    public boolean add(T oT) throws AppException {
        return oDAO.create(oT);
    }

    public boolean upd(T oT) throws AppException {
        return oDAO.update(oT);
    }

    public boolean del(Integer id) throws AppException {
        return oDAO.delete(id);
    }
}
