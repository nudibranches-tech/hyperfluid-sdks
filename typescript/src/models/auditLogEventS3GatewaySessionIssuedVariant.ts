// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type S3GatewaySessionIssuedLog,
  S3GatewaySessionIssuedLogSerializer,
} from "./s3GatewaySessionIssuedLog.js";

export interface AuditLogEventS3GatewaySessionIssuedVariant {
  data: S3GatewaySessionIssuedLog;
  type: "s3_gateway_session_issued";
}

/** Converts `AuditLogEventS3GatewaySessionIssuedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventS3GatewaySessionIssuedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventS3GatewaySessionIssuedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: S3GatewaySessionIssuedLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "s3_gateway_session_issued")
          : "s3_gateway_session_issued",
    };
  },

  serialize(value: AuditLogEventS3GatewaySessionIssuedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: S3GatewaySessionIssuedLogSerializer.serialize(value.data),
      type: value.type ?? "s3_gateway_session_issued",
    };
  },
};
