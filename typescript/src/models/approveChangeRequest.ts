// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";

export interface ApproveChangeRequest {
  /** The rule whose approval is given, at the version `can_approve` gives. */
  ruleId: string;
  ruleVersion: number;
  /** The subject the caller saw: an approval of anything else is 409 `approval_not_current`. */
  subjectHash: string;
}

/** Converts `ApproveChangeRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const ApproveChangeRequestSerializer = {
  parse(json: any, path = "$"): ApproveChangeRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["rule_id", "rule_version", "subject_hash"]),
      ruleId: decodeString(json["rule_id"], path, "rule_id"),
      ruleVersion: decodeInteger(json["rule_version"], path, "rule_version"),
      subjectHash: decodeString(json["subject_hash"], path, "subject_hash"),
    };
  },

  serialize(value: ApproveChangeRequest): any {
    return {
      ...extraProperties(value, ["ruleId", "ruleVersion", "subjectHash"]),
      rule_id: value.ruleId,
      rule_version: value.ruleVersion,
      subject_hash: value.subjectHash,
    };
  },
};
