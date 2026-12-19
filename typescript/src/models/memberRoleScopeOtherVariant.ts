// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** A scope path that names no environment of the organization. */
export interface MemberRoleScopeOtherVariant {
  scopePath: string;
  type: "other";
}

/** Converts `MemberRoleScopeOtherVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const MemberRoleScopeOtherVariantSerializer = {
  parse(json: any, path = "$"): MemberRoleScopeOtherVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["scope_path", "type"]),
      scopePath: decodeString(json["scope_path"], path, "scope_path"),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "other")
          : "other",
    };
  },

  serialize(value: MemberRoleScopeOtherVariant): any {
    return {
      ...extraProperties(value, ["scopePath", "type"]),
      scope_path: value.scopePath,
      type: value.type ?? "other",
    };
  },
};
