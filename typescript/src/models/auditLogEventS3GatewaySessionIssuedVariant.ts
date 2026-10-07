// this file is @generated
import { extraProperties } from "../json.js";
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
  parse(json: any): AuditLogEventS3GatewaySessionIssuedVariant {
    return {
      ...extraProperties(json, ["data", "type"]),
      data: S3GatewaySessionIssuedLogSerializer.parse(json["data"]),
      type: json["type"] ?? "s3_gateway_session_issued",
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
