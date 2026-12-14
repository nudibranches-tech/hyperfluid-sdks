// this file is @generated
import { decodeString } from "../decode.js";
/** Whether a release carries the check of an Example. */
export const CheckPlanState = {
  Written: "written",
  Unwritten: "unwritten",
  Absent: "absent",
} as const;
export type CheckPlanState = (typeof CheckPlanState)[keyof typeof CheckPlanState];

/** Converts `CheckPlanState` values from (`parse`) and to (`serialize`) their JSON form. */
export const CheckPlanStateSerializer = {
  parse(json: any, path = "$"): CheckPlanState {
    return decodeString(json, path) as CheckPlanState;
  },

  serialize(value: CheckPlanState | (string & {})): any {
    return value;
  },
};
