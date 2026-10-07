// this file is @generated
import { extraProperties } from "../json.js";
/** Condition of the import CR, as the operator last wrote it. */
export interface ManagedPostgresqlImportCondition {
  message: string;
  reason: string;
  status: string;
  type: string;
}

/** Converts `ManagedPostgresqlImportCondition` values from (`parse`) and to (`serialize`) their JSON form. */
export const ManagedPostgresqlImportConditionSerializer = {
  parse(json: any): ManagedPostgresqlImportCondition {
    return {
      ...extraProperties(json, ["message", "reason", "status", "type"]),
      message: json["message"],
      reason: json["reason"],
      status: json["status"],
      type: json["type"],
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
