// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface InvitationScopeOrganizationVariant {
  type: "organization";
}

/** Converts `InvitationScopeOrganizationVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const InvitationScopeOrganizationVariantSerializer = {
  parse(json: any, path = "$"): InvitationScopeOrganizationVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["type"]),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "organization")
          : "organization",
    };
  },

  serialize(value: InvitationScopeOrganizationVariant): any {
    return {
      ...extraProperties(value, ["type"]),
      type: value.type ?? "organization",
    };
  },
};
