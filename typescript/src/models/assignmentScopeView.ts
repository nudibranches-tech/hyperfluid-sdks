// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type InvitationEnvironmentRef,
  InvitationEnvironmentRefSerializer,
} from "./invitationEnvironmentRef.js";
import { type ScopeKind, ScopeKindSerializer } from "./scopeKind.js";

export interface AssignmentScopeView {
  /** Every environment of the assignment; empty for the whole organization. */
  environments: InvitationEnvironmentRef[];
  type: ScopeKind | (string & {});
}

/** Converts `AssignmentScopeView` values from (`parse`) and to (`serialize`) their JSON form. */
export const AssignmentScopeViewSerializer = {
  parse(json: any, path = "$"): AssignmentScopeView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["environments", "type"]),
      environments: decodeList(
        json["environments"],
        path,
        "environments",
        (item: any, p: string, i: number) =>
          InvitationEnvironmentRefSerializer.parse(item, decodePath(p, i))
      ),
      type: ScopeKindSerializer.parse(json["type"], decodePath(path, "type")),
    };
  },

  serialize(value: AssignmentScopeView): any {
    return {
      ...extraProperties(value, ["environments", "type"]),
      environments: value.environments.map((item: any) =>
        InvitationEnvironmentRefSerializer.serialize(item)
      ),
      type: ScopeKindSerializer.serialize(value.type),
    };
  },
};
