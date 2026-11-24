// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type ServiceAccountCredentialsIssuedLog,
  ServiceAccountCredentialsIssuedLogSerializer,
} from "./serviceAccountCredentialsIssuedLog.js";
/**
 * A service account's credentials left the console: downloaded, or a new
 * secret was requested (ADR-0062 S1b). Joins a tunnel opened as that
 * account to the principals who took its secret.
 */
export interface AuditLogEventServiceAccountCredentialsIssuedVariant {
  data: ServiceAccountCredentialsIssuedLog;
  type: "service_account_credentials_issued";
}

/** Converts `AuditLogEventServiceAccountCredentialsIssuedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventServiceAccountCredentialsIssuedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventServiceAccountCredentialsIssuedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: ServiceAccountCredentialsIssuedLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(
              json["type"],
              path,
              "type"
            ) as "service_account_credentials_issued")
          : "service_account_credentials_issued",
    };
  },

  serialize(value: AuditLogEventServiceAccountCredentialsIssuedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: ServiceAccountCredentialsIssuedLogSerializer.serialize(value.data),
      type: value.type ?? "service_account_credentials_issued",
    };
  },
};
