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
import { type ExplainReason, ExplainReasonSerializer } from "./explainReason.js";
import {
  type OpenRequestRefView,
  OpenRequestRefViewSerializer,
} from "./openRequestRefView.js";
import { type SystemRole, SystemRoleSerializer } from "./systemRole.js";
/**
 * Whether you may do something, and if not, why and what asking involves.
 * About your own access only; a resource you cannot read and one that does
 * not exist get the same answer.
 */
export interface AccessExplanation {
  action: string;
  allowed: boolean;
  /**
   * Members other than you who could approve: 0, 1, 2, or 3 for "3 or
   * more". Absent on an environment you cannot read.
   */
  approverCount?: number | null | undefined;
  minRole: SystemRole | (string & {});
  /** The roles you hold that reach the resource, by name. */
  myRolesHere: string[];
  openRequest?: OpenRequestRefView | null | undefined;
  reason: ExplainReason | (string & {});
  /** Asking would open a request. */
  requestable: boolean;
  resourceId: string;
}

/** Converts `AccessExplanation` values from (`parse`) and to (`serialize`) their JSON form. */
export const AccessExplanationSerializer = {
  parse(json: any, path = "$"): AccessExplanation {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "action",
        "allowed",
        "approver_count",
        "min_role",
        "my_roles_here",
        "open_request",
        "reason",
        "requestable",
        "resource_id",
      ]),
      action: decodeString(json["action"], path, "action"),
      allowed: decodeBoolean(json["allowed"], path, "allowed"),
      approverCount:
        json["approver_count"] != null
          ? decodeInteger(json["approver_count"], path, "approver_count")
          : json["approver_count"],
      minRole: SystemRoleSerializer.parse(json["min_role"], decodePath(path, "min_role")),
      myRolesHere: decodeList(
        json["my_roles_here"],
        path,
        "my_roles_here",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      openRequest:
        json["open_request"] != null
          ? OpenRequestRefViewSerializer.parse(
              json["open_request"],
              decodePath(path, "open_request")
            )
          : json["open_request"],
      reason: ExplainReasonSerializer.parse(json["reason"], decodePath(path, "reason")),
      requestable: decodeBoolean(json["requestable"], path, "requestable"),
      resourceId: decodeString(json["resource_id"], path, "resource_id"),
    };
  },

  serialize(value: AccessExplanation): any {
    return {
      ...extraProperties(value, [
        "action",
        "allowed",
        "approverCount",
        "minRole",
        "myRolesHere",
        "openRequest",
        "reason",
        "requestable",
        "resourceId",
      ]),
      action: value.action,
      allowed: value.allowed,
      approver_count: value.approverCount,
      min_role: SystemRoleSerializer.serialize(value.minRole),
      my_roles_here: value.myRolesHere,
      open_request:
        value.openRequest != null
          ? OpenRequestRefViewSerializer.serialize(value.openRequest)
          : value.openRequest,
      reason: ExplainReasonSerializer.serialize(value.reason),
      requestable: value.requestable,
      resource_id: value.resourceId,
    };
  },
};
