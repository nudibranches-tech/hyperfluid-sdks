// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject } from "../decode.js";

export interface OrganizationPolicies {
  mfaRequired: boolean;
  /** Members at the organization's verified domains must use its connection. */
  ssoRequired: boolean;
}

/** Converts `OrganizationPolicies` values from (`parse`) and to (`serialize`) their JSON form. */
export const OrganizationPoliciesSerializer = {
  parse(json: any, path = "$"): OrganizationPolicies {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["mfa_required", "sso_required"]),
      mfaRequired: decodeBoolean(json["mfa_required"], path, "mfa_required"),
      ssoRequired: decodeBoolean(json["sso_required"], path, "sso_required"),
    };
  },

  serialize(value: OrganizationPolicies): any {
    return {
      ...extraProperties(value, ["mfaRequired", "ssoRequired"]),
      mfa_required: value.mfaRequired,
      sso_required: value.ssoRequired,
    };
  },
};
