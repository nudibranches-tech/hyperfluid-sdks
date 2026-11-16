// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type ScmCredentialChangedLog,
  ScmCredentialChangedLogSerializer,
} from "./scmCredentialChangedLog.js";
/**
 * The git credential of a dev workstation was rotated, re-picked,
 * refreshed or re-minted (ADR-0058 D10.10). Always recorded, workstation
 * audit mode or not: a credential change is a tenant-level security
 * event, unlike the workstation transcript events. Names secrets and
 * logins, never a token.
 */
export interface AuditLogEventScmCredentialChangedVariant {
  data: ScmCredentialChangedLog;
  type: "scm_credential_changed";
}

/** Converts `AuditLogEventScmCredentialChangedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventScmCredentialChangedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventScmCredentialChangedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: ScmCredentialChangedLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "scm_credential_changed")
          : "scm_credential_changed",
    };
  },

  serialize(value: AuditLogEventScmCredentialChangedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: ScmCredentialChangedLogSerializer.serialize(value.data),
      type: value.type ?? "scm_credential_changed",
    };
  },
};
