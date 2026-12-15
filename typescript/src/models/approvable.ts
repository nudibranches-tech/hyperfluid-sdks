// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/** An approval the catalog's rules ask of the Change that the caller may give right now. */
export interface Approvable {
  /** Why the rule asks ("Apps reachable from outside are checked by IT"). */
  reason: string;
  ruleId: string;
  ruleVersion: number;
  /** What the approval binds to: send it back with the approval. */
  subjectHash: string;
}

/** Converts `Approvable` values from (`parse`) and to (`serialize`) their JSON form. */
export const ApprovableSerializer = {
  parse(json: any, path = "$"): Approvable {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["reason", "rule_id", "rule_version", "subject_hash"]),
      reason: decodeString(json["reason"], path, "reason"),
      ruleId: decodeString(json["rule_id"], path, "rule_id"),
      ruleVersion: decodeInteger(json["rule_version"], path, "rule_version"),
      subjectHash: decodeString(json["subject_hash"], path, "subject_hash"),
    };
  },

  serialize(value: Approvable): any {
    return {
      ...extraProperties(value, ["reason", "ruleId", "ruleVersion", "subjectHash"]),
      reason: value.reason,
      rule_id: value.ruleId,
      rule_version: value.ruleVersion,
      subject_hash: value.subjectHash,
    };
  },
};
