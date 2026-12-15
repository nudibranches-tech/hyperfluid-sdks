// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * Request changes on a Change in review instead of giving an approval a rule asks of it, at the
 * subject the reviewer read (as `can_approve` gives it): the Change goes back to its author as a
 * draft.
 */
export interface RequestChangesRequest {
  /** What has to change, 1 to 4000 characters once trimmed. */
  body: string;
  /** The rule whose approval the reviewer would give. */
  ruleId: string;
  /** The subject the reviewer read: a request about anything else is 409 `approval_not_current`. */
  subjectHash: string;
}

/** Converts `RequestChangesRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const RequestChangesRequestSerializer = {
  parse(json: any, path = "$"): RequestChangesRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["body", "rule_id", "subject_hash"]),
      body: decodeString(json["body"], path, "body"),
      ruleId: decodeString(json["rule_id"], path, "rule_id"),
      subjectHash: decodeString(json["subject_hash"], path, "subject_hash"),
    };
  },

  serialize(value: RequestChangesRequest): any {
    return {
      ...extraProperties(value, ["body", "ruleId", "subjectHash"]),
      body: value.body,
      rule_id: value.ruleId,
      subject_hash: value.subjectHash,
    };
  },
};
