// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath, decodeString } from "../decode.js";
import { type EgressRuleDto, EgressRuleDtoSerializer } from "./egressRuleDto.js";

export interface OrganizationEgressEntryDto {
  /** Absent keeps the stored flag of the same entry (a new entry: available). */
  applied?: boolean | null | undefined;
  /** RFC 3339, in the future: the entry stops opening anything then. */
  expiresAt?: string | null | undefined;
  /** A platform rule taken by reference (all its rules). */
  platformRule?: string | null | undefined;
  rule?: EgressRuleDto | null | undefined;
}

/** Converts `OrganizationEgressEntryDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const OrganizationEgressEntryDtoSerializer = {
  parse(json: any, path = "$"): OrganizationEgressEntryDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["applied", "expires_at", "platform_rule", "rule"]),
      applied:
        json["applied"] != null
          ? decodeBoolean(json["applied"], path, "applied")
          : json["applied"],
      expiresAt:
        json["expires_at"] != null
          ? decodeString(json["expires_at"], path, "expires_at")
          : json["expires_at"],
      platformRule:
        json["platform_rule"] != null
          ? decodeString(json["platform_rule"], path, "platform_rule")
          : json["platform_rule"],
      rule:
        json["rule"] != null
          ? EgressRuleDtoSerializer.parse(json["rule"], decodePath(path, "rule"))
          : json["rule"],
    };
  },

  serialize(value: OrganizationEgressEntryDto): any {
    return {
      ...extraProperties(value, ["applied", "expiresAt", "platformRule", "rule"]),
      applied: value.applied,
      expires_at: value.expiresAt,
      platform_rule: value.platformRule,
      rule:
        value.rule != null ? EgressRuleDtoSerializer.serialize(value.rule) : value.rule,
    };
  },
};
