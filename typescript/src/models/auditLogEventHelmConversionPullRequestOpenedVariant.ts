// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type HelmConversionPullRequestOpenedLog,
  HelmConversionPullRequestOpenedLogSerializer,
} from "./helmConversionPullRequestOpenedLog.js";
/** A pull request was opened on the registered host. */
export interface AuditLogEventHelmConversionPullRequestOpenedVariant {
  data: HelmConversionPullRequestOpenedLog;
  type: "helm_conversion_pull_request_opened";
}

/** Converts `AuditLogEventHelmConversionPullRequestOpenedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventHelmConversionPullRequestOpenedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventHelmConversionPullRequestOpenedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: HelmConversionPullRequestOpenedLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(
              json["type"],
              path,
              "type"
            ) as "helm_conversion_pull_request_opened")
          : "helm_conversion_pull_request_opened",
    };
  },

  serialize(value: AuditLogEventHelmConversionPullRequestOpenedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: HelmConversionPullRequestOpenedLogSerializer.serialize(value.data),
      type: value.type ?? "helm_conversion_pull_request_opened",
    };
  },
};
