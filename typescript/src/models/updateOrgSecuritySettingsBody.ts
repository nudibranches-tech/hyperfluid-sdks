// this file is @generated
import { extraProperties } from "../json.js";
/** Request to update organization security settings. */
export interface UpdateOrgSecuritySettingsBody {
  officeHoursEnabled?: boolean | null | undefined;
  officeHoursEndUtc?: string | null | undefined;
  officeHoursStartUtc?: string | null | undefined;
  zeroTrustMode?: boolean | null | undefined;
}

/** Converts `UpdateOrgSecuritySettingsBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateOrgSecuritySettingsBodySerializer = {
  parse(json: any): UpdateOrgSecuritySettingsBody {
    return {
      ...extraProperties(json, [
        "office_hours_enabled",
        "office_hours_end_utc",
        "office_hours_start_utc",
        "zero_trust_mode",
      ]),
      officeHoursEnabled: json["office_hours_enabled"],
      officeHoursEndUtc: json["office_hours_end_utc"],
      officeHoursStartUtc: json["office_hours_start_utc"],
      zeroTrustMode: json["zero_trust_mode"],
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
