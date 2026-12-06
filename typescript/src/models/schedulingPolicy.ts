// this file is @generated
import { decodeString } from "../decode.js";
/** vLLM `--scheduling-policy` values. */
export const SchedulingPolicy = {
  Fcfs: "fcfs",
  Priority: "priority",
} as const;
export type SchedulingPolicy = (typeof SchedulingPolicy)[keyof typeof SchedulingPolicy];

/** Converts `SchedulingPolicy` values from (`parse`) and to (`serialize`) their JSON form. */
export const SchedulingPolicySerializer = {
  parse(json: any, path = "$"): SchedulingPolicy {
    return decodeString(json, path) as SchedulingPolicy;
  },

  serialize(value: SchedulingPolicy | (string & {})): any {
    return value;
  },
};
