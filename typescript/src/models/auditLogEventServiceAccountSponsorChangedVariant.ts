// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type ServiceAccountSponsorChangedLog,
  ServiceAccountSponsorChangedLogSerializer,
} from "./serviceAccountSponsorChangedLog.js";
/** The sponsor of a service account changed. */
export interface AuditLogEventServiceAccountSponsorChangedVariant {
  data: ServiceAccountSponsorChangedLog;
  type: "service_account_sponsor_changed";
}

/** Converts `AuditLogEventServiceAccountSponsorChangedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventServiceAccountSponsorChangedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventServiceAccountSponsorChangedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: ServiceAccountSponsorChangedLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(
              json["type"],
              path,
              "type"
            ) as "service_account_sponsor_changed")
          : "service_account_sponsor_changed",
    };
  },

  serialize(value: AuditLogEventServiceAccountSponsorChangedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: ServiceAccountSponsorChangedLogSerializer.serialize(value.data),
      type: value.type ?? "service_account_sponsor_changed",
    };
  },
};
