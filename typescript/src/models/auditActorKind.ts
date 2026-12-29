// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Which kind of principal an audited `oauth_id` belongs to. `Platform` is a client the platform
 * created for its own components. `Unknown` is an id that matches no known principal, such as a
 * person the console has not recorded yet.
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
