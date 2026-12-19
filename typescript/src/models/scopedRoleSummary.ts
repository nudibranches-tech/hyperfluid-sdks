// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodeString } from "../decode.js";
/**
 * A role a member holds on environments, for the members lists: the role, how many
 * environments it applies to and the first few by name.
 */
export interface ScopedRoleSummary {
  environmentCount: number;
  /** The first three, by name. */
  environmentNames: string[];
  roleId: string;
  roleName: string;
}

/** Converts `ScopedRoleSummary` values from (`parse`) and to (`serialize`) their JSON form. */
export const ScopedRoleSummarySerializer = {
  parse(json: any, path = "$"): ScopedRoleSummary {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "environment_count",
        "environment_names",
        "role_id",
        "role_name",
      ]),
      environmentCount: decodeInteger(
        json["environment_count"],
        path,
        "environment_count"
      ),
      environmentNames: decodeList(
        json["environment_names"],
        path,
        "environment_names",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      roleId: decodeString(json["role_id"], path, "role_id"),
      roleName: decodeString(json["role_name"], path, "role_name"),
    };
  },

  serialize(value: ScopedRoleSummary): any {
    return {
      ...extraProperties(value, [
        "environmentCount",
        "environmentNames",
        "roleId",
        "roleName",
      ]),
      environment_count: value.environmentCount,
      environment_names: value.environmentNames,
      role_id: value.roleId,
      role_name: value.roleName,
    };
  },
};
