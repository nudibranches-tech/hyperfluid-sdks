// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type S3GatewayDecisionLog,
  S3GatewayDecisionLogSerializer,
} from "./s3GatewayDecisionLog.js";

export interface AuditLogEventS3GatewayDecisionVariant {
  data: S3GatewayDecisionLog;
  type: "s3_gateway_decision";
}

/** Converts `AuditLogEventS3GatewayDecisionVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventS3GatewayDecisionVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventS3GatewayDecisionVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: S3GatewayDecisionLogSerializer.parse(json["data"], decodePath(path, "data")),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "s3_gateway_decision")
          : "s3_gateway_decision",
    };
  },

  serialize(value: AuditLogEventS3GatewayDecisionVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: S3GatewayDecisionLogSerializer.serialize(value.data),
      type: value.type ?? "s3_gateway_decision",
    };
  },
};
