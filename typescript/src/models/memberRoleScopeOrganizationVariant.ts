// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** The whole organization. */
export interface MemberRoleScopeOrganizationVariant {
  type: "organization";
}

/** Converts `MemberRoleScopeOrganizationVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const MemberRoleScopeOrganizationVariantSerializer = {
  parse(json: any, path = "$"): MemberRoleScopeOrganizationVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["type"]),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "organization")
          : "organization",
    };
  },

  serialize(value: MemberRoleScopeOrganizationVariant): any {
    return {
      ...extraProperties(value, ["type"]),
      type: value.type ?? "organization",
    };
  },
};
