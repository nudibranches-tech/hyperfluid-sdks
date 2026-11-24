// this file is @generated
import { decodeString } from "../decode.js";
/** Whether a lifecycle rule runs. */
export const LifecycleRuleStatusInput = {
  Enabled: "enabled",
  Disabled: "disabled",
} as const;
export type LifecycleRuleStatusInput =
  (typeof LifecycleRuleStatusInput)[keyof typeof LifecycleRuleStatusInput];

/** Converts `LifecycleRuleStatusInput` values from (`parse`) and to (`serialize`) their JSON form. */
export const LifecycleRuleStatusInputSerializer = {
  parse(json: any, path = "$"): LifecycleRuleStatusInput {
    return decodeString(json, path) as LifecycleRuleStatusInput;
  },

  serialize(value: LifecycleRuleStatusInput | (string & {})): any {
    return value;
  },
};
