// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeDateTime, decodeObject, decodeString } from "../decode.js";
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
  parse(json: any, path = "$"): OrgSecuritySettingsResponse {
    decodeObject(json, path);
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
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      officeHoursEnabled: decodeBoolean(
        json["office_hours_enabled"],
        path,
        "office_hours_enabled"
      ),
      officeHoursEndUtc:
        json["office_hours_end_utc"] != null
          ? decodeString(json["office_hours_end_utc"], path, "office_hours_end_utc")
          : json["office_hours_end_utc"],
      officeHoursStartUtc:
        json["office_hours_start_utc"] != null
          ? decodeString(json["office_hours_start_utc"], path, "office_hours_start_utc")
          : json["office_hours_start_utc"],
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
      zeroTrustMode: decodeBoolean(json["zero_trust_mode"], path, "zero_trust_mode"),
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
