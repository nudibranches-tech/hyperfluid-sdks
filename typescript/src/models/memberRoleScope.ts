// this file is @generated
import { decodeObject } from "../decode.js";
import {
  type MemberRoleScopeEnvironmentVariant,
  MemberRoleScopeEnvironmentVariantSerializer,
} from "./memberRoleScopeEnvironmentVariant.js";
import {
  type MemberRoleScopeOrganizationVariant,
  MemberRoleScopeOrganizationVariantSerializer,
} from "./memberRoleScopeOrganizationVariant.js";
import {
  type MemberRoleScopeOtherVariant,
  MemberRoleScopeOtherVariantSerializer,
} from "./memberRoleScopeOtherVariant.js";

export interface MemberRoleScopeOrganization extends MemberRoleScopeOrganizationVariant {
  type: "organization";
}
export interface MemberRoleScopeEnvironment extends MemberRoleScopeEnvironmentVariant {
  type: "environment";
}
export interface MemberRoleScopeOther extends MemberRoleScopeOtherVariant {
  type: "other";
}

/** Where a role binding of a member applies. */
export type MemberRoleScope =
  | MemberRoleScopeOrganization
  | MemberRoleScopeEnvironment
  | MemberRoleScopeOther;

/** Converts `MemberRoleScope` values from (`parse`) and to (`serialize`) their JSON form. */
export const MemberRoleScopeSerializer = {
  parse(json: any, path = "$"): MemberRoleScope {
    decodeObject(json, path);
    switch (json["type"]) {
      case "organization":
        return {
          ...MemberRoleScopeOrganizationVariantSerializer.parse(json, path),
          type: "organization",
        };
      case "environment":
        return {
          ...MemberRoleScopeEnvironmentVariantSerializer.parse(json, path),
          type: "environment",
        };
      case "other":
        return {
          ...MemberRoleScopeOtherVariantSerializer.parse(json, path),
          type: "other",
        };
      default:
        // A variant added to the API after this SDK was generated, kept as received.
        return json;
    }
  },

  serialize(value: MemberRoleScope): any {
    switch (value.type) {
      case "organization":
        return {
          ...MemberRoleScopeOrganizationVariantSerializer.serialize(value),
          type: "organization",
        };
      case "environment":
        return {
          ...MemberRoleScopeEnvironmentVariantSerializer.serialize(value),
          type: "environment",
        };
      case "other":
        return {
          ...MemberRoleScopeOtherVariantSerializer.serialize(value),
          type: "other",
        };
      default:
        return value;
    }
  },
};
