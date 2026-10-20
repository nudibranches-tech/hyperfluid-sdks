// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Wire form is snake_case (`first_sight`), matching every other API enum in
 * this module (`Attribution`, `ScanState`, `FlowDirection`, `FlowVerdict`,
 * `RescanScope`) — camelCase stays confined to the CRD's OWN
 * `WorkloadScanTrigger` (`hf_lib_domain_core::workload_security::scan_crd`),
 * a genuinely different type this crate never derives `Serialize` for on
 * the API surface (see `crd_trigger()` in `workload_scan_sweeper_job.rs`,
 * the one place the two meet).
 */
export const WorkloadScanTrigger = {
  FirstSight: "first_sight",
  Scheduled: "scheduled",
  Manual: "manual",
} as const;
export type WorkloadScanTrigger =
  | (typeof WorkloadScanTrigger)[keyof typeof WorkloadScanTrigger]
  | (string & {});

/** Converts `WorkloadScanTrigger` values from (`parse`) and to (`serialize`) their JSON form. */
export const WorkloadScanTriggerSerializer = {
  parse(json: any, path = "$"): WorkloadScanTrigger {
    return decodeString(json, path);
  },

  serialize(value: WorkloadScanTrigger): any {
    return value;
  },
};
