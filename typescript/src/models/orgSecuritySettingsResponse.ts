// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
/** Response for organization security settings. */
export interface OrgSecuritySettingsResponse {
  createdAt: Date;
  officeHoursEnabled: boolean;
  officeHoursEndUtc?: string | null | undefined;
  officeHoursStartUtc?: string | null | undefined;
  organizationId: string;
  updatedAt: Date;
  zeroTrustMode: boolean;
}

/** Converts `OrgSecuritySettingsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const OrgSecuritySettingsResponseSerializer = {
  parse(json: any): OrgSecuritySettingsResponse {
    return {
      ...extraProperties(json, [
        "created_at",
        "office_hours_enabled",
        "office_hours_end_utc",
        "office_hours_start_utc",
        "organization_id",
        "updated_at",
        "zero_trust_mode",
      ]),
      createdAt: parseDateTime(json["created_at"]),
      officeHoursEnabled: json["office_hours_enabled"],
      officeHoursEndUtc: json["office_hours_end_utc"],
      officeHoursStartUtc: json["office_hours_start_utc"],
      organizationId: json["organization_id"],
      updatedAt: parseDateTime(json["updated_at"]),
      zeroTrustMode: json["zero_trust_mode"],
    };
  },

  serialize(value: OrgSecuritySettingsResponse): any {
    return {
      ...extraProperties(value, [
        "createdAt",
        "officeHoursEnabled",
        "officeHoursEndUtc",
        "officeHoursStartUtc",
        "organizationId",
        "updatedAt",
        "zeroTrustMode",
      ]),
      created_at: value.createdAt,
      office_hours_enabled: value.officeHoursEnabled,
      office_hours_end_utc: value.officeHoursEndUtc,
      office_hours_start_utc: value.officeHoursStartUtc,
      organization_id: value.organizationId,
      updated_at: value.updatedAt,
      zero_trust_mode: value.zeroTrustMode,
    };
  },
};
