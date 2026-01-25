package DataAccess.DAOs;

import DataAccess.DTOs.PasajeroDTO;
import DataAccess.Helpers.DataHelperSQLiteDAO;
import Infrastructure.AppException;

public class PasajeroDAO extends DataHelperSQLiteDAO<PasajeroDTO> {
    public PasajeroDAO() throws AppException {
        super(PasajeroDTO.class, "Pasajero", "IdPasajero");
    }
}