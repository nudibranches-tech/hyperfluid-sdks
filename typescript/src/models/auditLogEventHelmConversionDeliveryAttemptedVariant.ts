// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type HelmConversionDeliveryAttemptedLog,
  HelmConversionDeliveryAttemptedLogSerializer,
} from "./helmConversionDeliveryAttemptedLog.js";
/** The delivery gate said yes and the write secret may now be handed to the deliver Job (strict: no record, no secret). */
export interface AuditLogEventHelmConversionDeliveryAttemptedVariant {
  data: HelmConversionDeliveryAttemptedLog;
  type: "helm_conversion_delivery_attempted";
}

/** Converts `AuditLogEventHelmConversionDeliveryAttemptedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventHelmConversionDeliveryAttemptedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventHelmConversionDeliveryAttemptedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: HelmConversionDeliveryAttemptedLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(
              json["type"],
              path,
              "type"
            ) as "helm_conversion_delivery_attempted")
          : "helm_conversion_delivery_attempted",
    };
  },

  serialize(value: AuditLogEventHelmConversionDeliveryAttemptedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: HelmConversionDeliveryAttemptedLogSerializer.serialize(value.data),
      type: value.type ?? "helm_conversion_delivery_attempted",
    };
  },
};
