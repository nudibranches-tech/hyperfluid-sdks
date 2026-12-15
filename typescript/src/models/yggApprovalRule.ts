// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type Approver, ApproverSerializer } from "./approver.js";
import { type YggRuleCondition, YggRuleConditionSerializer } from "./yggRuleCondition.js";
/**
 * A rule of a catalog, as stored. Named `YggApprovalRule` in the API: the access requests' own
 * `ApprovalRule` is another schema of the console.
 */
export interface YggApprovalRule {
  approver: Approver;
  /**
   * The oldest version of the rule with its current condition and approver: an approval given
   * under any version from it on still counts (switching a rule off and on voids nothing).
   */
  basisVersion: number;
  createdAt: Date;
  createdBy?: string | null | undefined;
  enabled: boolean;
  id: string;
  /**
   * One sentence the requester and the approver read ("Apps reachable from outside are checked
   * by IT").
   */
  reason: string;
  /** Seeded by the platform with the catalog's defaults, not written by a person. */
  seeded: boolean;
  updatedAt: Date;
  updatedBy?: string | null | undefined;
  /**
   * Starts at 1, one more on every save that changes when it fires, who approves or whether it
   * is on (a new reason moves no version): an approval records the version of the rule that
   * asked for it.
   */
  version: number;
  when: YggRuleCondition;
}

/** Converts `YggApprovalRule` values from (`parse`) and to (`serialize`) their JSON form. */
export const YggApprovalRuleSerializer = {
  parse(json: any, path = "$"): YggApprovalRule {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "approver",
        "basis_version",
        "created_at",
        "created_by",
        "enabled",
        "id",
        "reason",
        "seeded",
        "updated_at",
        "updated_by",
        "version",
        "when",
      ]),
      approver: ApproverSerializer.parse(json["approver"], decodePath(path, "approver")),
      basisVersion: decodeInteger(json["basis_version"], path, "basis_version"),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      createdBy:
        json["created_by"] != null
          ? decodeString(json["created_by"], path, "created_by")
          : json["created_by"],
      enabled: decodeBoolean(json["enabled"], path, "enabled"),
      id: decodeString(json["id"], path, "id"),
      reason: decodeString(json["reason"], path, "reason"),
      seeded: decodeBoolean(json["seeded"], path, "seeded"),
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
      updatedBy:
        json["updated_by"] != null
          ? decodeString(json["updated_by"], path, "updated_by")
          : json["updated_by"],
      version: decodeInteger(json["version"], path, "version"),
      when: YggRuleConditionSerializer.parse(json["when"], decodePath(path, "when")),
    };
  },

  serialize(value: YggApprovalRule): any {
    return {
      ...extraProperties(value, [
        "approver",
        "basisVersion",
        "createdAt",
        "createdBy",
        "enabled",
        "id",
        "reason",
        "seeded",
        "updatedAt",
        "updatedBy",
        "version",
        "when",
      ]),
      approver: ApproverSerializer.serialize(value.approver),
      basis_version: value.basisVersion,
      created_at: value.createdAt,
      created_by: value.createdBy,
      enabled: value.enabled,
      id: value.id,
      reason: value.reason,
      seeded: value.seeded,
      updated_at: value.updatedAt,
      updated_by: value.updatedBy,
      version: value.version,
      when: YggRuleConditionSerializer.serialize(value.when),
    };
  },
};
