// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type WarningSeverity, WarningSeveritySerializer } from "./warningSeverity.js";

export interface DeleteWarning {
  message: string;
  severity: WarningSeverity | (string & {});
}

/** Converts `DeleteWarning` values from (`parse`) and to (`serialize`) their JSON form. */
export const DeleteWarningSerializer = {
  parse(json: any, path = "$"): DeleteWarning {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["message", "severity"]),
      message: decodeString(json["message"], path, "message"),
      severity: WarningSeveritySerializer.parse(
        json["severity"],
        decodePath(path, "severity")
      ),
    };
  },

  serialize(value: DeleteWarning): any {
    return {
      ...extraProperties(value, ["message", "severity"]),
      message: value.message,
      severity: WarningSeveritySerializer.serialize(value.severity),
    };
  },
};
