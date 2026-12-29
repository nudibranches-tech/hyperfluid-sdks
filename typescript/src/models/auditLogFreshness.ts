// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeDateTime, decodeObject } from "../decode.js";
/**
 * How far the durable audit log has been rolled up. Platform-wide, not per org: the rollup
 * advances one watermark for every tenant.
 */
export interface AuditLogFreshness {
  /**
   * `false` when this platform has no audit warehouse: every audit read is then empty because
   * nothing is recorded, not because nothing happened.
   */
  collectionEnabled: boolean;
  /**
   * Every decision ingested up to this instant has been rolled up into the durable log;
   * absent until the first rollup has run (or with no audit warehouse configured).
   */
  completeAsOf?: Date | null | undefined;
}

/** Converts `AuditLogFreshness` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogFreshnessSerializer = {
  parse(json: any, path = "$"): AuditLogFreshness {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["collection_enabled", "complete_as_of"]),
      collectionEnabled: decodeBoolean(
        json["collection_enabled"],
        path,
        "collection_enabled"
      ),
      completeAsOf:
        json["complete_as_of"] != null
          ? decodeDateTime(json["complete_as_of"], path, "complete_as_of")
          : json["complete_as_of"],
    };
  },

  serialize(value: AuditLogFreshness): any {
    return {
      ...extraProperties(value, ["collectionEnabled", "completeAsOf"]),
      collection_enabled: value.collectionEnabled,
      complete_as_of: value.completeAsOf,
    };
  },
};
