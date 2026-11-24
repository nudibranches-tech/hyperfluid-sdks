// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/**
 * A default retention as the audit records it: `GOVERNANCE` or
 * `COMPLIANCE`, and its period.
 */
export interface RetentionAudit {
  days?: number | null | undefined;
  mode: string;
  years?: number | null | undefined;
}

/** Converts `RetentionAudit` values from (`parse`) and to (`serialize`) their JSON form. */
export const RetentionAuditSerializer = {
  parse(json: any, path = "$"): RetentionAudit {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["days", "mode", "years"]),
      days:
        json["days"] != null ? decodeInteger(json["days"], path, "days") : json["days"],
      mode: decodeString(json["mode"], path, "mode"),
      years:
        json["years"] != null
          ? decodeInteger(json["years"], path, "years")
          : json["years"],
    };
  },

  serialize(value: RetentionAudit): any {
    return {
      ...extraProperties(value, ["days", "mode", "years"]),
      days: value.days,
      mode: value.mode,
      years: value.years,
    };
  },
};
