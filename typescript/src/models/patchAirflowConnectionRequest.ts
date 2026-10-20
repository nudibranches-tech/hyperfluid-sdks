// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type PermissionLevel, PermissionLevelSerializer } from "./permissionLevel.js";

export interface PatchAirflowConnectionRequest {
  bucketRef?: string | null | undefined;
  /**
   * Travels with `trino_ref`, never alone: a target edit replaces the whole
   * payload (see the `PATCH` handler), so changing the catalog of a Trino
   * connection names its dock again in the same request. The console form
   * reads both back from the projection, so it always has them to send.
   *
   * Same charset as the create body's, and checked for the same reason.
   */
  catalog?: string | null | undefined;
  managedPostgresqlRef?: string | null | undefined;
  permissionLevel?: PermissionLevel | null | undefined;
  /**
   * A collision challenge copied from the current safe projection. The
   * controller consumes it once after its own final observation.
   */
  takeoverChallenge?: string | null | undefined;
  trinoRef?: string | null | undefined;
}

/** Converts `PatchAirflowConnectionRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const PatchAirflowConnectionRequestSerializer = {
  parse(json: any, path = "$"): PatchAirflowConnectionRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "bucket_ref",
        "catalog",
        "managed_postgresql_ref",
        "permission_level",
        "takeover_challenge",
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
      managedPostgresqlRef:
        json["managed_postgresql_ref"] != null
          ? decodeString(json["managed_postgresql_ref"], path, "managed_postgresql_ref")
          : json["managed_postgresql_ref"],
      permissionLevel:
        json["permission_level"] != null
          ? PermissionLevelSerializer.parse(
              json["permission_level"],
              decodePath(path, "permission_level")
            )
          : json["permission_level"],
      takeoverChallenge:
        json["takeover_challenge"] != null
          ? decodeString(json["takeover_challenge"], path, "takeover_challenge")
          : json["takeover_challenge"],
      trinoRef:
        json["trino_ref"] != null
          ? decodeString(json["trino_ref"], path, "trino_ref")
          : json["trino_ref"],
    };
  },

  serialize(value: PatchAirflowConnectionRequest): any {
    return {
      ...extraProperties(value, [
        "bucketRef",
        "catalog",
        "managedPostgresqlRef",
        "permissionLevel",
        "takeoverChallenge",
        "trinoRef",
      ]),
      bucket_ref: value.bucketRef,
      catalog: value.catalog,
      managed_postgresql_ref: value.managedPostgresqlRef,
      permission_level:
        value.permissionLevel != null
          ? PermissionLevelSerializer.serialize(value.permissionLevel)
          : value.permissionLevel,
      takeover_challenge: value.takeoverChallenge,
      trino_ref: value.trinoRef,
    };
  },
};
