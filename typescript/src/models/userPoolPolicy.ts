// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject } from "../decode.js";

export interface UserPoolPolicy {
  /** `OrgFeature::UserPoolsEnabled`, deployment kill switch included. */
  enabled: boolean;
  openSignUp: boolean;
  organizationConnections: boolean;
  socialConnections: boolean;
  withoutMfa: boolean;
}

/** Converts `UserPoolPolicy` values from (`parse`) and to (`serialize`) their JSON form. */
export const UserPoolPolicySerializer = {
  parse(json: any, path = "$"): UserPoolPolicy {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "enabled",
        "open_sign_up",
        "organization_connections",
        "social_connections",
        "without_mfa",
      ]),
      enabled: decodeBoolean(json["enabled"], path, "enabled"),
      openSignUp: decodeBoolean(json["open_sign_up"], path, "open_sign_up"),
      organizationConnections: decodeBoolean(
        json["organization_connections"],
        path,
        "organization_connections"
      ),
      socialConnections: decodeBoolean(
        json["social_connections"],
        path,
        "social_connections"
      ),
      withoutMfa: decodeBoolean(json["without_mfa"], path, "without_mfa"),
    };
  },

  serialize(value: UserPoolPolicy): any {
    return {
      ...extraProperties(value, [
        "enabled",
        "openSignUp",
        "organizationConnections",
        "socialConnections",
        "withoutMfa",
      ]),
      enabled: value.enabled,
      open_sign_up: value.openSignUp,
      organization_connections: value.organizationConnections,
      social_connections: value.socialConnections,
      without_mfa: value.withoutMfa,
    };
  },
};
