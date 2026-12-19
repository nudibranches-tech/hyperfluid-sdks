// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type InvitationRoleAssignment,
  InvitationRoleAssignmentSerializer,
} from "./invitationRoleAssignment.js";
/** What an invitation gives, as the client writes it. */
export interface InvitationAccessRequest {
  /**
   * Must be true to send no role and no group: an invitation that gives nothing is a
   * member with no access.
   */
  allowEmpty?: boolean | undefined;
  /** At most 20; a role appears at most once. */
  assignments?: InvitationRoleAssignment[] | undefined;
  /** At most 20 groups of the organization. */
  groupIds?: string[] | undefined;
}

/** Converts `InvitationAccessRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const InvitationAccessRequestSerializer = {
  parse(json: any, path = "$"): InvitationAccessRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["allow_empty", "assignments", "group_ids"]),
      allowEmpty:
        json["allow_empty"] != null
          ? decodeBoolean(json["allow_empty"], path, "allow_empty")
          : undefined,
      assignments:
        json["assignments"] != null
          ? decodeList(
              json["assignments"],
              path,
              "assignments",
              (item: any, p: string, i: number) =>
                InvitationRoleAssignmentSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      groupIds:
        json["group_ids"] != null
          ? decodeList(
              json["group_ids"],
              path,
              "group_ids",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
    };
  },

  serialize(value: InvitationAccessRequest): any {
    return {
      ...extraProperties(value, ["allowEmpty", "assignments", "groupIds"]),
      allow_empty: value.allowEmpty,
      assignments:
        value.assignments != null
          ? value.assignments.map((item: any) =>
              InvitationRoleAssignmentSerializer.serialize(item)
            )
          : undefined,
      group_ids: value.groupIds,
    };
  },
};
