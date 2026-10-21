// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type S3GatewayGateDeniedLog,
  S3GatewayGateDeniedLogSerializer,
} from "./s3GatewayGateDeniedLog.js";
/**
 * A request the S3 gateway refused before any policy ran (unsigned,
 * unknown credential…). Unattributable to a principal by nature; kept
 * because it is the only record of a credential-forgery attempt.
 */
export interface AuditLogEventS3GatewayGateDeniedVariant {
  data: S3GatewayGateDeniedLog;
  type: "s3_gateway_gate_denied";
}

/** Converts `AuditLogEventS3GatewayGateDeniedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventS3GatewayGateDeniedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventS3GatewayGateDeniedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: S3GatewayGateDeniedLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "s3_gateway_gate_denied")
          : "s3_gateway_gate_denied",
    };
  },

  serialize(value: AuditLogEventS3GatewayGateDeniedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: S3GatewayGateDeniedLogSerializer.serialize(value.data),
      type: value.type ?? "s3_gateway_gate_denied",
    };
  },
};
