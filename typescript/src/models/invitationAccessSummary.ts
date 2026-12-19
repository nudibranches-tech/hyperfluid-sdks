// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type AccessMode, AccessModeSerializer } from "./accessMode.js";
import { type SummaryRole, SummaryRoleSerializer } from "./summaryRole.js";
/** What an invitation will give, for the list and the public preview. */
export interface InvitationAccessSummary {
  groupCount: number;
  /** Every group, by name: at most `MAX_GROUPS`. Empty on the public preview. */
  groupNames?: string[] | undefined;
  mode: AccessMode | (string & {});
  roles: SummaryRole[];
}

/** Converts `InvitationAccessSummary` values from (`parse`) and to (`serialize`) their JSON form. */
export const InvitationAccessSummarySerializer = {
  parse(json: any, path = "$"): InvitationAccessSummary {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["group_count", "group_names", "mode", "roles"]),
      groupCount: decodeInteger(json["group_count"], path, "group_count"),
      groupNames:
        json["group_names"] != null
          ? decodeList(
              json["group_names"],
              path,
              "group_names",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      mode: AccessModeSerializer.parse(json["mode"], decodePath(path, "mode")),
      roles: decodeList(json["roles"], path, "roles", (item: any, p: string, i: number) =>
        SummaryRoleSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: InvitationAccessSummary): any {
    return {
      ...extraProperties(value, ["groupCount", "groupNames", "mode", "roles"]),
      group_count: value.groupCount,
      group_names: value.groupNames,
      mode: AccessModeSerializer.serialize(value.mode),
      roles: value.roles.map((item: any) => SummaryRoleSerializer.serialize(item)),
    };
  },
};
