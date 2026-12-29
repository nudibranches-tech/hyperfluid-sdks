// this file is @generated
import { decodeString } from "../decode.js";
/** Role of a pod in a Nextflow environment, to read the logs of one role only. */
export const NextflowPodRole = {
  Head: "head",
  Task: "task",
  Cleanup: "cleanup",
} as const;
export type NextflowPodRole = (typeof NextflowPodRole)[keyof typeof NextflowPodRole];

/** Converts `NextflowPodRole` values from (`parse`) and to (`serialize`) their JSON form. */
export const NextflowPodRoleSerializer = {
  parse(json: any, path = "$"): NextflowPodRole {
    return decodeString(json, path) as NextflowPodRole;
  },

  serialize(value: NextflowPodRole | (string & {})): any {
    return value;
  },
};
