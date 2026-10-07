// this file is @generated
import { extraProperties } from "../json.js";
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
  parse(json: any): ActionResult {
    return {
      ...extraProperties(json, ["action_type_id", "executed", "message", "operation"]),
      actionTypeId: json["action_type_id"],
      executed: json["executed"],
      message: json["message"],
      operation: json["operation"],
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
