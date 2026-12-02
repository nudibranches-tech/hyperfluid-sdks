// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type HelmConversionPullRequestsConsentLog,
  HelmConversionPullRequestsConsentLogSerializer,
} from "./helmConversionPullRequestsConsentLog.js";
/** A repository's consent to pull requests was given or withdrawn, by a holder of `organization:update`. */
export interface AuditLogEventHelmConversionPullRequestsConsentVariant {
  data: HelmConversionPullRequestsConsentLog;
  type: "helm_conversion_pull_requests_consent";
}

/** Converts `AuditLogEventHelmConversionPullRequestsConsentVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventHelmConversionPullRequestsConsentVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventHelmConversionPullRequestsConsentVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: HelmConversionPullRequestsConsentLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(
              json["type"],
              path,
              "type"
            ) as "helm_conversion_pull_requests_consent")
          : "helm_conversion_pull_requests_consent",
    };
  },

  serialize(value: AuditLogEventHelmConversionPullRequestsConsentVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: HelmConversionPullRequestsConsentLogSerializer.serialize(value.data),
      type: value.type ?? "helm_conversion_pull_requests_consent",
    };
  },
};
