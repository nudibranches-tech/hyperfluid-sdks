// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type HelmConversionDeliveryFailedLog,
  HelmConversionDeliveryFailedLogSerializer,
} from "./helmConversionDeliveryFailedLog.js";
/** A delivery failed; the closed code only. */
export interface AuditLogEventHelmConversionDeliveryFailedVariant {
  data: HelmConversionDeliveryFailedLog;
  type: "helm_conversion_delivery_failed";
}

/** Converts `AuditLogEventHelmConversionDeliveryFailedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventHelmConversionDeliveryFailedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventHelmConversionDeliveryFailedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: HelmConversionDeliveryFailedLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(
              json["type"],
              path,
              "type"
            ) as "helm_conversion_delivery_failed")
          : "helm_conversion_delivery_failed",
    };
  },

  serialize(value: AuditLogEventHelmConversionDeliveryFailedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: HelmConversionDeliveryFailedLogSerializer.serialize(value.data),
      type: value.type ?? "helm_conversion_delivery_failed",
    };
  },
};
