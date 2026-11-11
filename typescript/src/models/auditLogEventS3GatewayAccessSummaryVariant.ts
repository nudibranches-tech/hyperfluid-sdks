// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type S3GatewayAccessSummaryLog,
  S3GatewayAccessSummaryLogSerializer,
} from "./s3GatewayAccessSummaryLog.js";
/**
 * Allowed reads or lists of a platform service account the S3 gateway
 * folded into one record per operation, session, bucket and window.
 */
export interface AuditLogEventS3GatewayAccessSummaryVariant {
  data: S3GatewayAccessSummaryLog;
  type: "s3_gateway_access_summary";
}

/** Converts `AuditLogEventS3GatewayAccessSummaryVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventS3GatewayAccessSummaryVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventS3GatewayAccessSummaryVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: S3GatewayAccessSummaryLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "s3_gateway_access_summary")
          : "s3_gateway_access_summary",
    };
  },

  serialize(value: AuditLogEventS3GatewayAccessSummaryVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: S3GatewayAccessSummaryLogSerializer.serialize(value.data),
      type: value.type ?? "s3_gateway_access_summary",
    };
  },
};
