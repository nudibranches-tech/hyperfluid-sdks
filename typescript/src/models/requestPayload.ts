// this file is @generated
import { decodeObject } from "../decode.js";
import {
  type RequestPayloadApprovalRuleChangeVariant,
  RequestPayloadApprovalRuleChangeVariantSerializer,
} from "./requestPayloadApprovalRuleChangeVariant.js";
import {
  type RequestPayloadFeatureVariant,
  RequestPayloadFeatureVariantSerializer,
} from "./requestPayloadFeatureVariant.js";
import {
  type RequestPayloadLlmKeyLimitVariant,
  RequestPayloadLlmKeyLimitVariantSerializer,
} from "./requestPayloadLlmKeyLimitVariant.js";
import {
  type RequestPayloadPermissionVariant,
  RequestPayloadPermissionVariantSerializer,
} from "./requestPayloadPermissionVariant.js";
import {
  type RequestPayloadQuotaVariant,
  RequestPayloadQuotaVariantSerializer,
} from "./requestPayloadQuotaVariant.js";
import {
  type RequestPayloadRoleChangeVariant,
  RequestPayloadRoleChangeVariantSerializer,
} from "./requestPayloadRoleChangeVariant.js";
import {
  type RequestPayloadServiceAccountAccessVariant,
  RequestPayloadServiceAccountAccessVariantSerializer,
} from "./requestPayloadServiceAccountAccessVariant.js";

export interface RequestPayloadPermission extends RequestPayloadPermissionVariant {
  kind: "permission";
}
export interface RequestPayloadApprovalRuleChange
  extends RequestPayloadApprovalRuleChangeVariant {
  kind: "approval_rule_change";
}
export interface RequestPayloadFeature extends RequestPayloadFeatureVariant {
  kind: "feature";
}
export interface RequestPayloadQuota extends RequestPayloadQuotaVariant {
  kind: "quota";
}
export interface RequestPayloadLlmKeyLimit extends RequestPayloadLlmKeyLimitVariant {
  kind: "llm_key_limit";
}
export interface RequestPayloadRoleChange extends RequestPayloadRoleChangeVariant {
  kind: "role_change";
}
export interface RequestPayloadServiceAccountAccess
  extends RequestPayloadServiceAccountAccessVariant {
  kind: "service_account_access";
}

/** The typed body of a request. */
export type RequestPayload =
  | RequestPayloadPermission
  | RequestPayloadApprovalRuleChange
  | RequestPayloadFeature
  | RequestPayloadQuota
  | RequestPayloadLlmKeyLimit
  | RequestPayloadRoleChange
  | RequestPayloadServiceAccountAccess;

/** Converts `RequestPayload` values from (`parse`) and to (`serialize`) their JSON form. */
export const RequestPayloadSerializer = {
  parse(json: any, path = "$"): RequestPayload {
    decodeObject(json, path);
    switch (json["kind"]) {
      case "permission":
        return {
          ...RequestPayloadPermissionVariantSerializer.parse(json, path),
          kind: "permission",
        };
      case "approval_rule_change":
        return {
          ...RequestPayloadApprovalRuleChangeVariantSerializer.parse(json, path),
          kind: "approval_rule_change",
        };
      case "feature":
        return {
          ...RequestPayloadFeatureVariantSerializer.parse(json, path),
          kind: "feature",
        };
      case "quota":
        return {
          ...RequestPayloadQuotaVariantSerializer.parse(json, path),
          kind: "quota",
        };
      case "llm_key_limit":
        return {
          ...RequestPayloadLlmKeyLimitVariantSerializer.parse(json, path),
          kind: "llm_key_limit",
        };
      case "role_change":
        return {
          ...RequestPayloadRoleChangeVariantSerializer.parse(json, path),
          kind: "role_change",
        };
      case "service_account_access":
        return {
          ...RequestPayloadServiceAccountAccessVariantSerializer.parse(json, path),
          kind: "service_account_access",
        };
      default:
        // A variant added to the API after this SDK was generated, kept as received.
        return json;
    }
  },

  serialize(value: RequestPayload): any {
    switch (value.kind) {
      case "permission":
        return {
          ...RequestPayloadPermissionVariantSerializer.serialize(value),
          kind: "permission",
        };
      case "approval_rule_change":
        return {
          ...RequestPayloadApprovalRuleChangeVariantSerializer.serialize(value),
          kind: "approval_rule_change",
        };
      case "feature":
        return {
          ...RequestPayloadFeatureVariantSerializer.serialize(value),
          kind: "feature",
        };
      case "quota":
        return {
          ...RequestPayloadQuotaVariantSerializer.serialize(value),
          kind: "quota",
        };
      case "llm_key_limit":
        return {
          ...RequestPayloadLlmKeyLimitVariantSerializer.serialize(value),
          kind: "llm_key_limit",
        };
      case "role_change":
        return {
          ...RequestPayloadRoleChangeVariantSerializer.serialize(value),
          kind: "role_change",
        };
      case "service_account_access":
        return {
          ...RequestPayloadServiceAccountAccessVariantSerializer.serialize(value),
          kind: "service_account_access",
        };
      default:
        return value;
    }
  },
};
