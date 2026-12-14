// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath, decodeString } from "../decode.js";
import { type Approver, ApproverSerializer } from "./approver.js";
import { type FactHeld, FactHeldSerializer } from "./factHeld.js";
import { type ResolvedApprover, ResolvedApproverSerializer } from "./resolvedApprover.js";
/** An approval a version needs: the rule that asks for it (at the version it was in), who, and why. */
export interface NeededApproval {
  approver: Approver;
  /**
   * The oldest version of the rule an approval may have been given under and still count: the
   * rule's condition and approver have not changed since.
   */
  basisVersion?: number | undefined;
  fact: FactHeld;
  reason: string;
  resolved?: ResolvedApprover | null | undefined;
  ruleId: string;
  ruleVersion: number;
}

/** Converts `NeededApproval` values from (`parse`) and to (`serialize`) their JSON form. */
export const NeededApprovalSerializer = {
  parse(json: any, path = "$"): NeededApproval {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "approver",
        "basis_version",
        "fact",
        "reason",
        "resolved",
        "rule_id",
        "rule_version",
      ]),
      approver: ApproverSerializer.parse(json["approver"], decodePath(path, "approver")),
      basisVersion:
        json["basis_version"] != null
          ? decodeInteger(json["basis_version"], path, "basis_version")
          : undefined,
      fact: FactHeldSerializer.parse(json["fact"], decodePath(path, "fact")),
      reason: decodeString(json["reason"], path, "reason"),
      resolved:
        json["resolved"] != null
          ? ResolvedApproverSerializer.parse(
              json["resolved"],
              decodePath(path, "resolved")
            )
          : json["resolved"],
      ruleId: decodeString(json["rule_id"], path, "rule_id"),
      ruleVersion: decodeInteger(json["rule_version"], path, "rule_version"),
    };
  },

  serialize(value: NeededApproval): any {
    return {
      ...extraProperties(value, [
        "approver",
        "basisVersion",
        "fact",
        "reason",
        "resolved",
        "ruleId",
        "ruleVersion",
      ]),
      approver: ApproverSerializer.serialize(value.approver),
      basis_version: value.basisVersion,
      fact: FactHeldSerializer.serialize(value.fact),
      reason: value.reason,
      resolved:
        value.resolved != null
          ? ResolvedApproverSerializer.serialize(value.resolved)
          : value.resolved,
      rule_id: value.ruleId,
      rule_version: value.ruleVersion,
    };
  },
};
