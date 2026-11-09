// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Which kind of principal an audited `oauth_id` resolved to. `Platform` is a
 * client the operator provisioned for the platform's own components in the
 * org's realm (Bifrost, the dock's Trino OAuth client, object-storage STS —
 * see `platform_identities`). `Unknown` covers both a human with no
 * `user_identities` row yet and a subject nobody owns.
 */
export const AuditActorKind = {
  User: "user",
  ServiceAccount: "service_account",
  Platform: "platform",
  Unknown: "unknown",
} as const;
export type AuditActorKind = (typeof AuditActorKind)[keyof typeof AuditActorKind];

/** Converts `AuditActorKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditActorKindSerializer = {
  parse(json: any, path = "$"): AuditActorKind {
    return decodeString(json, path) as AuditActorKind;
  },

  serialize(value: AuditActorKind | (string & {})): any {
    return value;
  },
};
