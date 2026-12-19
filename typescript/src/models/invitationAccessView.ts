// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type AccessMode, AccessModeSerializer } from "./accessMode.js";
import { type AssignmentView, AssignmentViewSerializer } from "./assignmentView.js";
import { type GroupView, GroupViewSerializer } from "./groupView.js";
/** Everything the editor needs to show and change the access of a pending invitation. */
export interface InvitationAccessView {
  assignments: AssignmentView[];
  groups: GroupView[];
  /** The `role_id` of a legacy invitation. */
  legacyRoleId?: string | null | undefined;
  mode: AccessMode | (string & {});
}

/** Converts `InvitationAccessView` values from (`parse`) and to (`serialize`) their JSON form. */
export const InvitationAccessViewSerializer = {
  parse(json: any, path = "$"): InvitationAccessView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["assignments", "groups", "legacy_role_id", "mode"]),
      assignments: decodeList(
        json["assignments"],
        path,
        "assignments",
        (item: any, p: string, i: number) =>
          AssignmentViewSerializer.parse(item, decodePath(p, i))
      ),
      groups: decodeList(
        json["groups"],
        path,
        "groups",
        (item: any, p: string, i: number) =>
          GroupViewSerializer.parse(item, decodePath(p, i))
      ),
      legacyRoleId:
        json["legacy_role_id"] != null
          ? decodeString(json["legacy_role_id"], path, "legacy_role_id")
          : json["legacy_role_id"],
      mode: AccessModeSerializer.parse(json["mode"], decodePath(path, "mode")),
    };
  },

  serialize(value: InvitationAccessView): any {
    return {
      ...extraProperties(value, ["assignments", "groups", "legacyRoleId", "mode"]),
      assignments: value.assignments.map((item: any) =>
        AssignmentViewSerializer.serialize(item)
      ),
      groups: value.groups.map((item: any) => GroupViewSerializer.serialize(item)),
      legacy_role_id: value.legacyRoleId,
      mode: AccessModeSerializer.serialize(value.mode),
    };
  },
};
