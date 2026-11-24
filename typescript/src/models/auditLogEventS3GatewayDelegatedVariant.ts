// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type S3GatewayDelegatedLog,
  S3GatewayDelegatedLogSerializer,
} from "./s3GatewayDelegatedLog.js";
/** A bucket operation the S3 gateway delegated to the platform's control backend. */
export interface AuditLogEventS3GatewayDelegatedVariant {
  data: S3GatewayDelegatedLog;
  type: "s3_gateway_delegated";
}

/** Converts `AuditLogEventS3GatewayDelegatedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventS3GatewayDelegatedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventS3GatewayDelegatedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: S3GatewayDelegatedLogSerializer.parse(json["data"], decodePath(path, "data")),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "s3_gateway_delegated")
          : "s3_gateway_delegated",
    };
  },

  serialize(value: AuditLogEventS3GatewayDelegatedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: S3GatewayDelegatedLogSerializer.serialize(value.data),
      type: value.type ?? "s3_gateway_delegated",
    };
  },
};
