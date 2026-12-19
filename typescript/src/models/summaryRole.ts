// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type ScopeKind, ScopeKindSerializer } from "./scopeKind.js";
/** One line of an invitation's summary: small, no ids. */
export interface SummaryRole {
  /** Environments the role applies to; 0 for the whole organization. */
  environmentCount: number;
  /** The first three, by name. Empty on the public preview. */
  environmentNames: string[];
  /** The role is the default one of a legacy invitation that named none. */
  implicitDefault?: boolean | undefined;
  roleName: string;
  scope: ScopeKind | (string & {});
}

/** Converts `SummaryRole` values from (`parse`) and to (`serialize`) their JSON form. */
export const SummaryRoleSerializer = {
  parse(json: any, path = "$"): SummaryRole {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "environment_count",
        "environment_names",
        "implicit_default",
        "role_name",
        "scope",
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
      implicitDefault:
        json["implicit_default"] != null
          ? decodeBoolean(json["implicit_default"], path, "implicit_default")
          : undefined,
      roleName: decodeString(json["role_name"], path, "role_name"),
      scope: ScopeKindSerializer.parse(json["scope"], decodePath(path, "scope")),
    };
  },

  serialize(value: SummaryRole): any {
    return {
      ...extraProperties(value, [
        "environmentCount",
        "environmentNames",
        "implicitDefault",
        "roleName",
        "scope",
      ]),
      environment_count: value.environmentCount,
      environment_names: value.environmentNames,
      implicit_default: value.implicitDefault,
      role_name: value.roleName,
      scope: ScopeKindSerializer.serialize(value.scope),
    };
  },
};
