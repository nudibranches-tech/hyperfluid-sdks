// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface ManagedPostgresqlUserCrdSpecResponse {
  clusterName: string;
  permissionLevel: string;
  username: string;
}

/** Converts `ManagedPostgresqlUserCrdSpecResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ManagedPostgresqlUserCrdSpecResponseSerializer = {
  parse(json: any, path = "$"): ManagedPostgresqlUserCrdSpecResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["cluster_name", "permission_level", "username"]),
      clusterName: decodeString(json["cluster_name"], path, "cluster_name"),
      permissionLevel: decodeString(json["permission_level"], path, "permission_level"),
      username: decodeString(json["username"], path, "username"),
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
