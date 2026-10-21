// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface CreatePostgresqlDataContainerRequestBody {
  dataDockId: string;
  /**
   * Managed PostgreSQL user whose credentials back the catalog. Must be a
   * read-only (`viewer`) user of a DBaaS cluster in the same organization
   * — the console derives the connection secret from the user's CRD
   * status, so arbitrary secrets can no longer be linked.
   */
  managedPostgresqlUserId: string;
  /** Trino catalog name. */
  name: string;
}

/** Converts `CreatePostgresqlDataContainerRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreatePostgresqlDataContainerRequestBodySerializer = {
  parse(json: any, path = "$"): CreatePostgresqlDataContainerRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data_dock_id", "managed_postgresql_user_id", "name"]),
      dataDockId: decodeString(json["data_dock_id"], path, "data_dock_id"),
      managedPostgresqlUserId: decodeString(
        json["managed_postgresql_user_id"],
        path,
        "managed_postgresql_user_id"
      ),
      name: decodeString(json["name"], path, "name"),
    };
  },

  serialize(value: CreatePostgresqlDataContainerRequestBody): any {
    return {
      ...extraProperties(value, ["dataDockId", "managedPostgresqlUserId", "name"]),
      data_dock_id: value.dataDockId,
      managed_postgresql_user_id: value.managedPostgresqlUserId,
      name: value.name,
    };
  },
};
