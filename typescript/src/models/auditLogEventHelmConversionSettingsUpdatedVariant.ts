// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type HelmConversionSettingsUpdatedLog,
  HelmConversionSettingsUpdatedLogSerializer,
} from "./helmConversionSettingsUpdatedLog.js";
/** An environment's Helm Conversion settings changed (inference key, its kind, the model). */
export interface AuditLogEventHelmConversionSettingsUpdatedVariant {
  data: HelmConversionSettingsUpdatedLog;
  type: "helm_conversion_settings_updated";
}

/** Converts `AuditLogEventHelmConversionSettingsUpdatedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventHelmConversionSettingsUpdatedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventHelmConversionSettingsUpdatedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: HelmConversionSettingsUpdatedLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(
              json["type"],
              path,
              "type"
            ) as "helm_conversion_settings_updated")
          : "helm_conversion_settings_updated",
    };
  },

  serialize(value: AuditLogEventHelmConversionSettingsUpdatedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: HelmConversionSettingsUpdatedLogSerializer.serialize(value.data),
      type: value.type ?? "helm_conversion_settings_updated",
    };
  },
};
