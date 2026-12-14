package fr.snipertvmc.essentialsxgui.managers.database.tables;

import fr.snipertvmc.essentialsxgui.Main;
import fr.snipertvmc.essentialsxgui.utilities.ConsoleLogger;
import fr.snipertvmc.essentialsxgui.utilities.type.JsonUtils;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

public class JailsTableManager {


	// -------------------------------------------------- //


	public void initialize(boolean useSQLite) {

		String tableName = Main.getInstance().getConfiguration().getStorageTablePrefix() + "jails_data";

		String jailsData = useSQLite ?

				"CREATE TABLE IF NOT EXISTS " + tableName + " ("
						+ "jail_id INTEGER PRIMARY KEY AUTOINCREMENT,"

						+ "jail_name TEXT NOT NULL UNIQUE,"
						+ "jail_data TEXT NOT NULL,"

						+ "created_at TEXT DEFAULT CURRENT_TIMESTAMP)" :

				"CREATE TABLE IF NOT EXISTS " + tableName + " ("
						+ "jail_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,"

						+ "jail_name VARCHAR(16) NOT NULL UNIQUE,"
						+ "jail_data JSON NOT NULL,"

						+ "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,"
						+ "updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP)";

		try (Connection connection = Main.getInstance().getDatabaseManager().getStorage().getConnection();
		     PreparedStatement preparedStatement = connection.prepareStatement(jailsData)) {

			preparedStatement.execute();

		} catch (SQLException e) {
			ConsoleLogger.error("Table creation error " + tableName + " : " + e.getMessage());
		}
	}


	// -------------------------------------------------- //


	public boolean isJailExists(String jailName) {

		String tableName = Main.getInstance().getConfiguration().getStorageTablePrefix() + "jails_data";

		String sql = "SELECT 1 FROM " + tableName + " WHERE jail_name = ? LIMIT 1";

		try (Connection connection = Main.getInstance().getDatabaseManager().getStorage().getConnection();
		     PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

			preparedStatement.setString(1, jailName);
			try (ResultSet resultSet = preparedStatement.executeQuery()) {
				return resultSet.next();
			}

		} catch (SQLException e) {
			throw new RuntimeException("Error verifying jail existence: " + jailName, e);
		}
	}


	// -------------------------------------------------- //


	public void insertJail(String jailName, Map<String, Object> jailsRaw) {

		String tableName = Main.getInstance().getConfiguration().getStorageTablePrefix() + "jails_data";

		String sql = "INSERT INTO " + tableName + " (jail_name, jail_data) VALUES (?, ?)";

		try (Connection connection = Main.getInstance().getDatabaseManager().getStorage().getConnection();
		     PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

			preparedStatement.setString(1, jailName);
			preparedStatement.setString(2, JsonUtils.mapToJson(jailsRaw));
			preparedStatement.executeUpdate();

		} catch (SQLException e) {
			throw new RuntimeException("Line insertion error: " + jailName, e);
		}
	}


	// -------------------------------------------------- //


	public Map<String, Object> fetchJails() {

		String tableName = Main.getInstance().getConfiguration().getStorageTablePrefix() + "jails_data";

		String sql = "SELECT jail_name, jail_data FROM " + tableName;

		try (Connection connection = Main.getInstance().getDatabaseManager().getStorage().getConnection();
		     PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

			ResultSet resultSet = preparedStatement.executeQuery();

			Map<String, Object> jails = new HashMap<>();

			while (resultSet.next()) {
				jails.put(resultSet.getString("jail_name"), JsonUtils.jsonToMap(resultSet.getString("jail_data")));
			}

			return jails;

		} catch (SQLException e) {
			throw new RuntimeException("Error retrieving all jails", e);
		}
	}


	// -------------------------------------------------- //


	public void updateJail(String jailName, Map<String, Object> jailsRaw) {

		String tableName = Main.getInstance().getConfiguration().getStorageTablePrefix() + "jails_data";

		String sql = "UPDATE " + tableName + " SET jail_data = ? WHERE jail_name = ?";

		try (Connection connection = Main.getInstance().getDatabaseManager().getStorage().getConnection();
		     PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

			preparedStatement.setObject(1, JsonUtils.mapToJson(jailsRaw));
			preparedStatement.setString(2, jailName);
			preparedStatement.executeUpdate();

		} catch (SQLException e) {
			throw new RuntimeException("Error updating the jail: " + jailName, e);
		}
	}


	public void updateJails(Map<String, Object> jails) {
		for (Map.Entry<String, Object> entry : jails.entrySet()) {
			if (!isJailExists(entry.getKey())) {
				insertJail(entry.getKey(), (Map<String, Object>) entry.getValue());
				continue;
			}
			updateJail(entry.getKey(), (Map<String, Object>) entry.getValue());
		}
	}


	// -------------------------------------------------- //
}
