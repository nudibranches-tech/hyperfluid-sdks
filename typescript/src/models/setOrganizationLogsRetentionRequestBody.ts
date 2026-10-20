// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";
/**
 * Body to set an org's per-org logs retention (ADR-0020 query-time visibility
 * clamp). `null` clears the clamp (the org sees the full global window); a
 * value must be within `1..=30` days.
 */
export interface SetOrganizationLogsRetentionRequestBody {
  logsRetentionDays?: number | null | undefined;
}

/** Converts `SetOrganizationLogsRetentionRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const SetOrganizationLogsRetentionRequestBodySerializer = {
  parse(json: any, path = "$"): SetOrganizationLogsRetentionRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["logs_retention_days"]),
      logsRetentionDays:
        json["logs_retention_days"] != null
          ? decodeInteger(json["logs_retention_days"], path, "logs_retention_days")
          : json["logs_retention_days"],
    };
  },

  serialize(value: SetOrganizationLogsRetentionRequestBody): any {
    return {
      ...extraProperties(value, ["logsRetentionDays"]),
      logs_retention_days: value.logsRetentionDays,
    };
  },
};
