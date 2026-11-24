// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type RetentionAudit, RetentionAuditSerializer } from "./retentionAudit.js";
/** Audit payload of a default retention change on a locked bucket. */
export interface BucketObjectLockUpdatedLog {
  /** `user:<user id>` or `sa:<client id>`. */
  actor: string;
  current?: RetentionAudit | null | undefined;
  /** `console` (REST) or `s3` (delegated). */
  origin: string;
  previous?: RetentionAudit | null | undefined;
  /** `<environment slug>/<object name>`. */
  resourceId: string;
}

/** Converts `BucketObjectLockUpdatedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const BucketObjectLockUpdatedLogSerializer = {
  parse(json: any, path = "$"): BucketObjectLockUpdatedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["actor", "current", "origin", "previous", "resource_id"]),
      actor: decodeString(json["actor"], path, "actor"),
      current:
        json["current"] != null
          ? RetentionAuditSerializer.parse(json["current"], decodePath(path, "current"))
          : json["current"],
      origin: decodeString(json["origin"], path, "origin"),
      previous:
        json["previous"] != null
          ? RetentionAuditSerializer.parse(json["previous"], decodePath(path, "previous"))
          : json["previous"],
      resourceId: decodeString(json["resource_id"], path, "resource_id"),
    };
  },

  serialize(value: BucketObjectLockUpdatedLog): any {
    return {
      ...extraProperties(value, ["actor", "current", "origin", "previous", "resourceId"]),
      actor: value.actor,
      current:
        value.current != null
          ? RetentionAuditSerializer.serialize(value.current)
          : value.current,
      origin: value.origin,
      previous:
        value.previous != null
          ? RetentionAuditSerializer.serialize(value.previous)
          : value.previous,
      resource_id: value.resourceId,
    };
  },
};
