// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type HelmConversionRepositoryRegisteredLog,
  HelmConversionRepositoryRegisteredLogSerializer,
} from "./helmConversionRepositoryRegisteredLog.js";
/** A repository was registered for Helm Conversion (ADR-0072), with the registrant's attestation. Ids, the default ref and the token-scope verdict only. */
export interface AuditLogEventHelmConversionRepositoryRegisteredVariant {
  data: HelmConversionRepositoryRegisteredLog;
  type: "helm_conversion_repository_registered";
}

/** Converts `AuditLogEventHelmConversionRepositoryRegisteredVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventHelmConversionRepositoryRegisteredVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventHelmConversionRepositoryRegisteredVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: HelmConversionRepositoryRegisteredLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(
              json["type"],
              path,
              "type"
            ) as "helm_conversion_repository_registered")
          : "helm_conversion_repository_registered",
    };
  },

  serialize(value: AuditLogEventHelmConversionRepositoryRegisteredVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: HelmConversionRepositoryRegisteredLogSerializer.serialize(value.data),
      type: value.type ?? "helm_conversion_repository_registered",
    };
  },
};
