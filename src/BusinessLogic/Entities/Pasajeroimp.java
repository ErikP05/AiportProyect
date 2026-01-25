package BusinessLogic.Entities;

import BusinessLogic.Interfaces.IPasajeroService;
import DataAccess.DAOs.PasajeroDAO;
import DataAccess.DTOs.PasajeroDTO;
import Infrastructure.AppException;

public class Pasajeroimp implements IPasajeroService {
	private final PasajeroDAO pasajeroDAO;

	public Pasajeroimp() throws AppException {
		this.pasajeroDAO = new PasajeroDAO();
	}

	@Override
	public boolean registrarPasajero(String nombre, String apellido, String cedula, String email, String uidRfid, String fechaNacimiento, int idSexo) throws Exception {
		PasajeroDTO pasajero = new PasajeroDTO(null, idSexo, nombre, apellido, cedula, uidRfid, email, fechaNacimiento, null);
		return pasajeroDAO.create(pasajero);
	}

	@Override
	public boolean eliminarPasajero(int idPasajero) throws Exception {
		return pasajeroDAO.delete(idPasajero);
	}

	@Override
	public boolean actualizarPasajero(int idPasajero, String nombre, String apellido, String email) throws Exception {
		PasajeroDTO pasajero = pasajeroDAO.readBy(idPasajero);
		if (pasajero == null) return false;
		pasajero.setNombre(nombre);
		pasajero.setApellido(apellido);
		pasajero.setEmail(email);
		return pasajeroDAO.update(pasajero);
	}
}
