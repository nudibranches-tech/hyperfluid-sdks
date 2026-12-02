// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type HelmConversionBranchPushedLog,
  HelmConversionBranchPushedLogSerializer,
} from "./helmConversionBranchPushedLog.js";
/** A conversion branch reached the forge, whatever came of the pull request. */
export interface AuditLogEventHelmConversionBranchPushedVariant {
  data: HelmConversionBranchPushedLog;
  type: "helm_conversion_branch_pushed";
}

/** Converts `AuditLogEventHelmConversionBranchPushedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventHelmConversionBranchPushedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventHelmConversionBranchPushedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: HelmConversionBranchPushedLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "helm_conversion_branch_pushed")
          : "helm_conversion_branch_pushed",
    };
  },

  serialize(value: AuditLogEventHelmConversionBranchPushedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: HelmConversionBranchPushedLogSerializer.serialize(value.data),
      type: value.type ?? "helm_conversion_branch_pushed",
    };
  },
};
