// this file is @generated
import { extraProperties, pickProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type Role, RoleSerializer } from "./role.js";
import {
  type ScopedRoleSummary,
  ScopedRoleSummarySerializer,
} from "./scopedRoleSummary.js";
import { type User, UserSerializer } from "./user.js";

export interface UserWithRoles extends User {
  /**
   * Groups of the organization the member belongs to. A member with no role, no scoped
   * role and no group has no access.
   */
  groupCount: number;
  /** The names of those groups, sorted. */
  groupNames: string[];
  /** The member's organization-wide roles. */
  roles: Role[];
  /**
   * The roles the member holds on environments only: each with how many environments it
   * applies to and the first three by name.
   */
  scopedRoles: ScopedRoleSummary[];
}

/** Converts `UserWithRoles` values from (`parse`) and to (`serialize`) their JSON form. */
export const UserWithRolesSerializer = {
  parse(json: any, path = "$"): UserWithRoles {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "group_count",
        "group_names",
        "roles",
        "scoped_roles",
        "created_at",
        "email",
        "first_name",
        "id",
        "last_name",
      ]),
      ...pickProperties(UserSerializer.parse(json, path), [
        "createdAt",
        "email",
        "firstName",
        "id",
        "lastName",
      ]),
      groupCount: decodeInteger(json["group_count"], path, "group_count"),
      groupNames: decodeList(
        json["group_names"],
        path,
        "group_names",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      roles: decodeList(json["roles"], path, "roles", (item: any, p: string, i: number) =>
        RoleSerializer.parse(item, decodePath(p, i))
      ),
      scopedRoles: decodeList(
        json["scoped_roles"],
        path,
        "scoped_roles",
        (item: any, p: string, i: number) =>
          ScopedRoleSummarySerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: UserWithRoles): any {
    return {
      ...extraProperties(value, [
        "groupCount",
        "groupNames",
        "roles",
        "scopedRoles",
        "createdAt",
        "email",
        "firstName",
        "id",
        "lastName",
      ]),
      ...pickProperties(UserSerializer.serialize(value), [
        "created_at",
        "email",
        "first_name",
        "id",
        "last_name",
      ]),
      group_count: value.groupCount,
      group_names: value.groupNames,
      roles: value.roles.map((item: any) => RoleSerializer.serialize(item)),
      scoped_roles: value.scopedRoles.map((item: any) =>
        ScopedRoleSummarySerializer.serialize(item)
      ),
    };
  },
};
