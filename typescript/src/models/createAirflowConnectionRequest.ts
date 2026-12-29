// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type AirflowConnectionPermissionLevel,
  AirflowConnectionPermissionLevelSerializer,
} from "./airflowConnectionPermissionLevel.js";

export interface CreateAirflowConnectionRequest {
  /** Name of the `HFBucket` to connect to, for a bucket connection. */
  bucketRef?: string | null | undefined;
  /**
   * The Trino catalog every session on the connection opens against.
   * REQUIRED with `trino_ref`, and refused with either other target.
   */
  catalog?: string | null | undefined;
  connId: string;
  /**
   * Name of the `ManagedPostgreSQL` to connect to, for a Postgres
   * connection. Exactly one of this, `bucket_ref` and `trino_ref` is given,
   * and which one it is decides the connection's type.
   */
  managedPostgresqlRef?: string | null | undefined;
  permissionLevel?: AirflowConnectionPermissionLevel | null | undefined;
  /**
   * Name of the Trino `DataDock` to connect to, for a Trino connection.
   * Requires `catalog` beside it.
   */
  trinoRef?: string | null | undefined;
}

/** Converts `CreateAirflowConnectionRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateAirflowConnectionRequestSerializer = {
  parse(json: any, path = "$"): CreateAirflowConnectionRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "bucket_ref",
        "catalog",
        "conn_id",
        "managed_postgresql_ref",
        "permission_level",
        "trino_ref",
      ]),
      bucketRef:
        json["bucket_ref"] != null
          ? decodeString(json["bucket_ref"], path, "bucket_ref")
          : json["bucket_ref"],
      catalog:
        json["catalog"] != null
          ? decodeString(json["catalog"], path, "catalog")
          : json["catalog"],
      connId: decodeString(json["conn_id"], path, "conn_id"),
      managedPostgresqlRef:
        json["managed_postgresql_ref"] != null
          ? decodeString(json["managed_postgresql_ref"], path, "managed_postgresql_ref")
          : json["managed_postgresql_ref"],
      permissionLevel:
        json["permission_level"] != null
          ? AirflowConnectionPermissionLevelSerializer.parse(
              json["permission_level"],
              decodePath(path, "permission_level")
            )
          : json["permission_level"],
      trinoRef:
        json["trino_ref"] != null
          ? decodeString(json["trino_ref"], path, "trino_ref")
          : json["trino_ref"],
    };
  },

  serialize(value: CreateAirflowConnectionRequest): any {
    return {
      ...extraProperties(value, [
        "bucketRef",
        "catalog",
        "connId",
        "managedPostgresqlRef",
        "permissionLevel",
        "trinoRef",
      ]),
      bucket_ref: value.bucketRef,
      catalog: value.catalog,
      conn_id: value.connId,
      managed_postgresql_ref: value.managedPostgresqlRef,
      permission_level:
        value.permissionLevel != null
          ? AirflowConnectionPermissionLevelSerializer.serialize(value.permissionLevel)
          : value.permissionLevel,
      trino_ref: value.trinoRef,
    };
  },
};
