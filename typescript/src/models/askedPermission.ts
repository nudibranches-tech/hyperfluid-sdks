// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface AskedPermission {
  /** The permission key a 403 named (`required_permission`). */
  permission: string;
  /**
   * The scope path the 403 named (`resource`); absent or blank is
   * organization-wide.
   */
  scope?: string | null | undefined;
}

/** Converts `AskedPermission` values from (`parse`) and to (`serialize`) their JSON form. */
export const AskedPermissionSerializer = {
  parse(json: any, path = "$"): AskedPermission {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["permission", "scope"]),
      permission: decodeString(json["permission"], path, "permission"),
      scope:
        json["scope"] != null
          ? decodeString(json["scope"], path, "scope")
          : json["scope"],
    };
  },

  serialize(value: AskedPermission): any {
    return {
      ...extraProperties(value, ["permission", "scope"]),
      permission: value.permission,
      scope: value.scope,
    };
  },
};
