// this file is @generated
import { decodeObject } from "../decode.js";
import {
  type AuditCredentialApiKeyVariant,
  AuditCredentialApiKeyVariantSerializer,
} from "./auditCredentialApiKeyVariant.js";
import {
  type AuditCredentialServiceAccountVariant,
  AuditCredentialServiceAccountVariantSerializer,
} from "./auditCredentialServiceAccountVariant.js";

export interface AuditCredentialApiKey extends AuditCredentialApiKeyVariant {
  type: "api_key";
}
export interface AuditCredentialServiceAccount
  extends AuditCredentialServiceAccountVariant {
  type: "service_account";
}

/**
 * Whose credential made the call. The console resolves the organization and
 * the actor from it.
 */
export type AuditCredential = AuditCredentialApiKey | AuditCredentialServiceAccount;

/** Converts `AuditCredential` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditCredentialSerializer = {
  parse(json: any, path = "$"): AuditCredential {
    decodeObject(json, path);
    switch (json["type"]) {
      case "api_key":
        return {
          ...AuditCredentialApiKeyVariantSerializer.parse(json, path),
          type: "api_key",
        };
      case "service_account":
        return {
          ...AuditCredentialServiceAccountVariantSerializer.parse(json, path),
          type: "service_account",
        };
      default:
        // A variant added to the API after this SDK was generated, kept as received.
        return json;
    }
  },

  serialize(value: AuditCredential): any {
    switch (value.type) {
      case "api_key":
        return {
          ...AuditCredentialApiKeyVariantSerializer.serialize(value),
          type: "api_key",
        };
      case "service_account":
        return {
          ...AuditCredentialServiceAccountVariantSerializer.serialize(value),
          type: "service_account",
        };
      default:
        return value;
    }
  },
};
