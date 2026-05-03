package com.jcaa.usersmanagement.infrastructure.adapter.persistence.mapper;

import com.jcaa.usersmanagement.domain.enums.UserRole;
import com.jcaa.usersmanagement.domain.enums.UserStatus;
import com.jcaa.usersmanagement.domain.model.UserModel;
import com.jcaa.usersmanagement.domain.valueobject.UserEmail;
import com.jcaa.usersmanagement.domain.valueobject.UserId;
import com.jcaa.usersmanagement.domain.valueobject.UserName;
import com.jcaa.usersmanagement.domain.valueobject.UserPassword;
import com.jcaa.usersmanagement.infrastructure.adapter.persistence.entity.UserEntity;
import com.jcaa.usersmanagement.infrastructure.adapter.persistence.exception.PersistenceException;

import lombok.experimental.UtilityClass;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@UtilityClass
public final class UserPersistenceMapper {

  public static UserEntity fromResultSetToEntity(final ResultSet resultSet) {
    try {
      return new UserEntity(
          resultSet.getString("id"),
          resultSet.getString("name"),
          resultSet.getString("email"),
          resultSet.getString("password"),
          resultSet.getString("role"),
          resultSet.getString("status"),
          resultSet.getString("created_at"),
          resultSet.getString("updated_at"));
    } catch (final SQLException exception) {
      throw PersistenceException.becauseReadFailed(exception);
    }
  }

  public static UserModel fromEntityToModel(final UserEntity entity) {
    return new UserModel(
        new UserId(entity.id()),
        new UserName(entity.name()),
        new UserEmail(entity.email()),
        UserPassword.fromHash(entity.password()),
        UserRole.fromString(entity.role()),
        UserStatus.fromString(entity.status()));
  }

  public static UserModel fromResultSetToModel(final ResultSet resultSet) {
    return fromEntityToModel(fromResultSetToEntity(resultSet));
  }

  public static List<UserModel> fromResultSetToModelList(final ResultSet resultSet) {
    final List<UserModel> users = new ArrayList<>();
    try {
      while (resultSet.next()) {
        users.add(fromResultSetToModel(resultSet));
      }
    } catch (final SQLException exception) {
      throw PersistenceException.becauseReadFailed(exception);
    }
    return users;
  }
}