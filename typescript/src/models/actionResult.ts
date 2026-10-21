// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodeString } from "../decode.js";
/**
 * Result of executing an [`ActionType`] — the DML ran (and was audited via
 * query history); this reports the outcome, not the affected rows.
 */
export interface ActionResult {
  actionTypeId: string;
  executed: boolean;
  message: string;
  operation: string;
}

/** Converts `ActionResult` values from (`parse`) and to (`serialize`) their JSON form. */
export const ActionResultSerializer = {
  parse(json: any, path = "$"): ActionResult {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["action_type_id", "executed", "message", "operation"]),
      actionTypeId: decodeString(json["action_type_id"], path, "action_type_id"),
      executed: decodeBoolean(json["executed"], path, "executed"),
      message: decodeString(json["message"], path, "message"),
      operation: decodeString(json["operation"], path, "operation"),
    };
  },

  serialize(value: ActionResult): any {
    return {
      ...extraProperties(value, ["actionTypeId", "executed", "message", "operation"]),
      action_type_id: value.actionTypeId,
      executed: value.executed,
      message: value.message,
      operation: value.operation,
    };
  },
};
