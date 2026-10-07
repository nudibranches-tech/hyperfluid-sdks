// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
/**
 * How far the durable audit log has been rolled up. Platform-wide, not per org: the rollup
 * advances one watermark for every tenant.
 */
export interface AuditLogFreshness {
  /**
   * Every decision ingested up to this instant has been rolled up into the durable log;
   * `None` until the first rollup has run (or with no audit warehouse configured).
   */
  completeAsOf?: Date | null | undefined;
}

/** Converts `AuditLogFreshness` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogFreshnessSerializer = {
  parse(json: any): AuditLogFreshness {
    return {
      ...extraProperties(json, ["complete_as_of"]),
      completeAsOf:
        json["complete_as_of"] != null
          ? parseDateTime(json["complete_as_of"])
          : json["complete_as_of"],
    };
  },

  serialize(value: AuditLogFreshness): any {
    return {
      ...extraProperties(value, ["completeAsOf"]),
      complete_as_of: value.completeAsOf,
    };
  },
};
