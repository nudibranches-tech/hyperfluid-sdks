// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * Detail view of a PostgreSQL connector with the linked DBaaS context
 * resolved (cluster + user), as served to the catalog detail page.
 */
export interface PostgresqlConnectorDetail {
  clusterId?: string | null | undefined;
  clusterName?: string | null | undefined;
  dataDockId: string;
  id: string;
  managedPostgresqlUserId?: string | null | undefined;
  name: string;
  /** Permission level of the linked user (always `viewer` for non-legacy rows). */
  permissionLevel?: string | null | undefined;
  secretName: string;
  /** Username of the linked managed PostgreSQL user. */
  username?: string | null | undefined;
}

/** Converts `PostgresqlConnectorDetail` values from (`parse`) and to (`serialize`) their JSON form. */
export const PostgresqlConnectorDetailSerializer = {
  parse(json: any, path = "$"): PostgresqlConnectorDetail {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "cluster_id",
        "cluster_name",
        "data_dock_id",
        "id",
        "managed_postgresql_user_id",
        "name",
        "permission_level",
        "secret_name",
        "username",
      ]),
      clusterId:
        json["cluster_id"] != null
          ? decodeString(json["cluster_id"], path, "cluster_id")
          : json["cluster_id"],
      clusterName:
        json["cluster_name"] != null
          ? decodeString(json["cluster_name"], path, "cluster_name")
          : json["cluster_name"],
      dataDockId: decodeString(json["data_dock_id"], path, "data_dock_id"),
      id: decodeString(json["id"], path, "id"),
      managedPostgresqlUserId:
        json["managed_postgresql_user_id"] != null
          ? decodeString(
              json["managed_postgresql_user_id"],
              path,
              "managed_postgresql_user_id"
            )
          : json["managed_postgresql_user_id"],
      name: decodeString(json["name"], path, "name"),
      permissionLevel:
        json["permission_level"] != null
          ? decodeString(json["permission_level"], path, "permission_level")
          : json["permission_level"],
      secretName: decodeString(json["secret_name"], path, "secret_name"),
      username:
        json["username"] != null
          ? decodeString(json["username"], path, "username")
          : json["username"],
    };
  },

  serialize(value: PostgresqlConnectorDetail): any {
    return {
      ...extraProperties(value, [
        "clusterId",
        "clusterName",
        "dataDockId",
        "id",
        "managedPostgresqlUserId",
        "name",
        "permissionLevel",
        "secretName",
        "username",
      ]),
      cluster_id: value.clusterId,
      cluster_name: value.clusterName,
      data_dock_id: value.dataDockId,
      id: value.id,
      managed_postgresql_user_id: value.managedPostgresqlUserId,
      name: value.name,
      permission_level: value.permissionLevel,
      secret_name: value.secretName,
      username: value.username,
    };
  },
};
