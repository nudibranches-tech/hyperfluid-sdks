// this file is @generated
import { extraProperties } from "../json.js";

export interface ManagedPostgresqlUserCrdSpecResponse {
  clusterName: string;
  permissionLevel: string;
  username: string;
}

/** Converts `ManagedPostgresqlUserCrdSpecResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ManagedPostgresqlUserCrdSpecResponseSerializer = {
  parse(json: any): ManagedPostgresqlUserCrdSpecResponse {
    return {
      ...extraProperties(json, ["cluster_name", "permission_level", "username"]),
      clusterName: json["cluster_name"],
      permissionLevel: json["permission_level"],
      username: json["username"],
    };
  },

  serialize(value: ManagedPostgresqlUserCrdSpecResponse): any {
    return {
      ...extraProperties(value, ["clusterName", "permissionLevel", "username"]),
      cluster_name: value.clusterName,
      permission_level: value.permissionLevel,
      username: value.username,
    };
  },
};
