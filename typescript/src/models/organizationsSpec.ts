// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeList, decodeObject, decodeString } from "../decode.js";

export interface OrganizationsSpec {
  enabled: boolean;
  /** Roles a member can hold in an organization. */
  roles?: string[] | undefined;
}

/** Converts `OrganizationsSpec` values from (`parse`) and to (`serialize`) their JSON form. */
export const OrganizationsSpecSerializer = {
  parse(json: any, path = "$"): OrganizationsSpec {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["enabled", "roles"]),
      enabled: decodeBoolean(json["enabled"], path, "enabled"),
      roles:
        json["roles"] != null
          ? decodeList(json["roles"], path, "roles", (item: any, p: string, i: number) =>
              decodeString(item, p, i)
            )
          : undefined,
    };
  },

  serialize(value: OrganizationsSpec): any {
    return {
      ...extraProperties(value, ["enabled", "roles"]),
      enabled: value.enabled,
      roles: value.roles,
    };
  },
};
