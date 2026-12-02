// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type HelmConversionRepositoryDeletedLog,
  HelmConversionRepositoryDeletedLogSerializer,
} from "./helmConversionRepositoryDeletedLog.js";
/** A Helm Conversion repository was deleted; its active runs were cancelled first. */
export interface AuditLogEventHelmConversionRepositoryDeletedVariant {
  data: HelmConversionRepositoryDeletedLog;
  type: "helm_conversion_repository_deleted";
}

/** Converts `AuditLogEventHelmConversionRepositoryDeletedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventHelmConversionRepositoryDeletedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventHelmConversionRepositoryDeletedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: HelmConversionRepositoryDeletedLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(
              json["type"],
              path,
              "type"
            ) as "helm_conversion_repository_deleted")
          : "helm_conversion_repository_deleted",
    };
  },

  serialize(value: AuditLogEventHelmConversionRepositoryDeletedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: HelmConversionRepositoryDeletedLogSerializer.serialize(value.data),
      type: value.type ?? "helm_conversion_repository_deleted",
    };
  },
};
