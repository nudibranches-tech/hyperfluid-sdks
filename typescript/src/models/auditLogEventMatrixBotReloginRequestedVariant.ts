// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type MatrixBotReloginRequestedLog,
  MatrixBotReloginRequestedLogSerializer,
} from "./matrixBotReloginRequestedLog.js";
/**
 * A user asked for an alert Matrix bot to log in again. Names the bot and the
 * secrets, never a value.
 */
export interface AuditLogEventMatrixBotReloginRequestedVariant {
  data: MatrixBotReloginRequestedLog;
  type: "matrix_bot_relogin_requested";
}

/** Converts `AuditLogEventMatrixBotReloginRequestedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventMatrixBotReloginRequestedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventMatrixBotReloginRequestedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: MatrixBotReloginRequestedLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "matrix_bot_relogin_requested")
          : "matrix_bot_relogin_requested",
    };
  },

  serialize(value: AuditLogEventMatrixBotReloginRequestedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: MatrixBotReloginRequestedLogSerializer.serialize(value.data),
      type: value.type ?? "matrix_bot_relogin_requested",
    };
  },
};
