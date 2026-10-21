// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** Condition of the import CR, as the operator last wrote it. */
export interface ManagedPostgresqlImportCondition {
  message: string;
  reason: string;
  status: string;
  type: string;
}

/** Converts `ManagedPostgresqlImportCondition` values from (`parse`) and to (`serialize`) their JSON form. */
export const ManagedPostgresqlImportConditionSerializer = {
  parse(json: any, path = "$"): ManagedPostgresqlImportCondition {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["message", "reason", "status", "type"]),
      message: decodeString(json["message"], path, "message"),
      reason: decodeString(json["reason"], path, "reason"),
      status: decodeString(json["status"], path, "status"),
      type: decodeString(json["type"], path, "type"),
    };
  },

  serialize(value: ManagedPostgresqlImportCondition): any {
    return {
      ...extraProperties(value, ["message", "reason", "status", "type"]),
      message: value.message,
      reason: value.reason,
      status: value.status,
      type: value.type,
    };
  },
};
