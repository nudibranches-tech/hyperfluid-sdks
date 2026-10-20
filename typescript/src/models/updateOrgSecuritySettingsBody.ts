// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodeString } from "../decode.js";
/** Request to update organization security settings. */
export interface UpdateOrgSecuritySettingsBody {
  officeHoursEnabled?: boolean | null | undefined;
  officeHoursEndUtc?: string | null | undefined;
  officeHoursStartUtc?: string | null | undefined;
  zeroTrustMode?: boolean | null | undefined;
}

/** Converts `UpdateOrgSecuritySettingsBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateOrgSecuritySettingsBodySerializer = {
  parse(json: any, path = "$"): UpdateOrgSecuritySettingsBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "office_hours_enabled",
        "office_hours_end_utc",
        "office_hours_start_utc",
        "zero_trust_mode",
      ]),
      officeHoursEnabled:
        json["office_hours_enabled"] != null
          ? decodeBoolean(json["office_hours_enabled"], path, "office_hours_enabled")
          : json["office_hours_enabled"],
      officeHoursEndUtc:
        json["office_hours_end_utc"] != null
          ? decodeString(json["office_hours_end_utc"], path, "office_hours_end_utc")
          : json["office_hours_end_utc"],
      officeHoursStartUtc:
        json["office_hours_start_utc"] != null
          ? decodeString(json["office_hours_start_utc"], path, "office_hours_start_utc")
          : json["office_hours_start_utc"],
      zeroTrustMode:
        json["zero_trust_mode"] != null
          ? decodeBoolean(json["zero_trust_mode"], path, "zero_trust_mode")
          : json["zero_trust_mode"],
    };
  },

  serialize(value: UpdateOrgSecuritySettingsBody): any {
    return {
      ...extraProperties(value, [
        "officeHoursEnabled",
        "officeHoursEndUtc",
        "officeHoursStartUtc",
        "zeroTrustMode",
      ]),
      office_hours_enabled: value.officeHoursEnabled,
      office_hours_end_utc: value.officeHoursEndUtc,
      office_hours_start_utc: value.officeHoursStartUtc,
      zero_trust_mode: value.zeroTrustMode,
    };
  },
};
