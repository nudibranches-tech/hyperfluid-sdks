// this file is @generated
import { extraProperties } from "../json.js";
import { type WarningSeverity, WarningSeveritySerializer } from "./warningSeverity.js";

export interface DeleteWarning {
  message: string;
  severity: WarningSeverity;
}

/** Converts `DeleteWarning` values from (`parse`) and to (`serialize`) their JSON form. */
export const DeleteWarningSerializer = {
  parse(json: any): DeleteWarning {
    return {
      ...extraProperties(json, ["message", "severity"]),
      message: json["message"],
      severity: WarningSeveritySerializer.parse(json["severity"]),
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
