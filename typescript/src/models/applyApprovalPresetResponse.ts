// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type AccessRequestResponse,
  AccessRequestResponseSerializer,
} from "./accessRequestResponse.js";
import { type ApprovalRuleKey, ApprovalRuleKeySerializer } from "./approvalRuleKey.js";

export interface ApplyApprovalPresetResponse {
  /** One `approval_rule_change` request per rule whose count differs from the preset. */
  requests: AccessRequestResponse[];
  /** The rules already at the preset's count. */
  unchanged: (ApprovalRuleKey | (string & {}))[];
}

/** Converts `ApplyApprovalPresetResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ApplyApprovalPresetResponseSerializer = {
  parse(json: any, path = "$"): ApplyApprovalPresetResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["requests", "unchanged"]),
      requests: decodeList(
        json["requests"],
        path,
        "requests",
        (item: any, p: string, i: number) =>
          AccessRequestResponseSerializer.parse(item, decodePath(p, i))
      ),
      unchanged: decodeList(
        json["unchanged"],
        path,
        "unchanged",
        (item: any, p: string, i: number) =>
          ApprovalRuleKeySerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: ApplyApprovalPresetResponse): any {
    return {
      ...extraProperties(value, ["requests", "unchanged"]),
      requests: value.requests.map((item: any) =>
        AccessRequestResponseSerializer.serialize(item)
      ),
      unchanged: value.unchanged.map((item: any) =>
        ApprovalRuleKeySerializer.serialize(item)
      ),
    };
  },
};
