// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Role of a pod inside a Nextflow environment's task namespace (ADR-0050 §3),
 * the value of the `hyperfluid.nudibranches.tech/nextflow-role` pod label the
 * operator (head, cleanup) and the platform `k8s.pod` config (tasks) stamp.
 * A closed enum mapped to a static label value, so narrowing a Nextflow run's
 * logs to one role adds no user text to the LogsQL filter.
 */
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
