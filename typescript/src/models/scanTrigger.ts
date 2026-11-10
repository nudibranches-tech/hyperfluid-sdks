// this file is @generated
import { decodeString } from "../decode.js";
/**
 * What requested a scan (DB `registry_scan_trigger` ENUM). Mirrors the
 * `ScanTrigger` carried on the `RegistryScan` CRD (`hf_lib_domain_core`); kept
 * as a separate console-DB enum so the domain crate takes no console dep.
 */
export const ScanTrigger = {
  Push: "push",
  Scheduled: "scheduled",
  Manual: "manual",
} as const;
export type ScanTrigger = (typeof ScanTrigger)[keyof typeof ScanTrigger];

/** Converts `ScanTrigger` values from (`parse`) and to (`serialize`) their JSON form. */
export const ScanTriggerSerializer = {
  parse(json: any, path = "$"): ScanTrigger {
    return decodeString(json, path) as ScanTrigger;
  },

  serialize(value: ScanTrigger | (string & {})): any {
    return value;
  },
};
