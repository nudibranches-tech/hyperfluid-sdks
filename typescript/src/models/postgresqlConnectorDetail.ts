// this file is @generated
import { extraProperties } from "../json.js";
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
  parse(json: any): PostgresqlConnectorDetail {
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
      clusterId: json["cluster_id"],
      clusterName: json["cluster_name"],
      dataDockId: json["data_dock_id"],
      id: json["id"],
      managedPostgresqlUserId: json["managed_postgresql_user_id"],
      name: json["name"],
      permissionLevel: json["permission_level"],
      secretName: json["secret_name"],
      username: json["username"],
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
