// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type EnvironmentClassifiedLog,
  EnvironmentClassifiedLogSerializer,
} from "./environmentClassifiedLog.js";
/** An administrator labelled an environment or changed whether it is discoverable. */
export interface AuditLogEventEnvironmentClassifiedVariant {
  data: EnvironmentClassifiedLog;
  type: "environment_classified";
}

/** Converts `AuditLogEventEnvironmentClassifiedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventEnvironmentClassifiedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventEnvironmentClassifiedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: EnvironmentClassifiedLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "environment_classified")
          : "environment_classified",
    };
  },

  serialize(value: AuditLogEventEnvironmentClassifiedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: EnvironmentClassifiedLogSerializer.serialize(value.data),
      type: value.type ?? "environment_classified",
    };
  },
};
