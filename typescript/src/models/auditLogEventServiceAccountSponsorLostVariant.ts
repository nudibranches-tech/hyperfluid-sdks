// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type ServiceAccountSponsorLostLog,
  ServiceAccountSponsorLostLogSerializer,
} from "./serviceAccountSponsorLostLog.js";
/** The sponsor of a service account is gone or no longer entitled to sponsor it. */
export interface AuditLogEventServiceAccountSponsorLostVariant {
  data: ServiceAccountSponsorLostLog;
  type: "service_account_sponsor_lost";
}

/** Converts `AuditLogEventServiceAccountSponsorLostVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventServiceAccountSponsorLostVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventServiceAccountSponsorLostVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: ServiceAccountSponsorLostLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "service_account_sponsor_lost")
          : "service_account_sponsor_lost",
    };
  },

  serialize(value: AuditLogEventServiceAccountSponsorLostVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: ServiceAccountSponsorLostLogSerializer.serialize(value.data),
      type: value.type ?? "service_account_sponsor_lost",
    };
  },
};
