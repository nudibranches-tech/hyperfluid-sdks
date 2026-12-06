// this file is @generated
import { decodeString } from "../decode.js";
/**
 * The approval rule a request resolves to: how many distinct approvers it
 * needs. One key per family of request, so an organization can ask more of
 * the sensitive ones.
 */
export const ApprovalRuleKey = {
  Permission: "permission",
  PermissionSensitive: "permission_sensitive",
  Feature: "feature",
  Quota: "quota",
  LlmKeyLimit: "llm_key_limit",
  ServiceAccount: "service_account",
} as const;
export type ApprovalRuleKey = (typeof ApprovalRuleKey)[keyof typeof ApprovalRuleKey];

/** Converts `ApprovalRuleKey` values from (`parse`) and to (`serialize`) their JSON form. */
export const ApprovalRuleKeySerializer = {
  parse(json: any, path = "$"): ApprovalRuleKey {
    return decodeString(json, path) as ApprovalRuleKey;
  },

  serialize(value: ApprovalRuleKey | (string & {})): any {
    return value;
  },
};
