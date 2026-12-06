// this file is @generated
import { decodeString } from "../decode.js";

export const RequestKind = {
  Permission: "permission",
  Feature: "feature",
  Quota: "quota",
  LlmKeyLimit: "llm_key_limit",
  ApprovalRuleChange: "approval_rule_change",
  RoleChange: "role_change",
  ServiceAccountAccess: "service_account_access",
} as const;
export type RequestKind = (typeof RequestKind)[keyof typeof RequestKind];

/** Converts `RequestKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const RequestKindSerializer = {
  parse(json: any, path = "$"): RequestKind {
    return decodeString(json, path) as RequestKind;
  },

  serialize(value: RequestKind | (string & {})): any {
    return value;
  },
};
