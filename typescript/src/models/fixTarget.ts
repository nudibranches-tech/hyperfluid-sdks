// this file is @generated
import { decodeString } from "../decode.js";
/** A closed list of screens a fix can point at; a fix never carries a command. */
export const FixTarget = {
  AppEnvironment: "app_environment",
  AppWorkload: "app_workload",
  AppDeploys: "app_deploys",
  DatabaseOverview: "database_overview",
  DatabaseMetrics: "database_metrics",
} as const;
export type FixTarget = (typeof FixTarget)[keyof typeof FixTarget];

/** Converts `FixTarget` values from (`parse`) and to (`serialize`) their JSON form. */
export const FixTargetSerializer = {
  parse(json: any, path = "$"): FixTarget {
    return decodeString(json, path) as FixTarget;
  },

  serialize(value: FixTarget | (string & {})): any {
    return value;
  },
};
