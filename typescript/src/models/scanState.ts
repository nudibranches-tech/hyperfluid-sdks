// this file is @generated
/**
 * The lifecycle of a scanned digest as the UI should read it — derived, not
 * stored (see [`crate::hf_console::domain::workload_security::risk::scan_state`]).
 */
export const ScanState = {
  NeverScanned: "never_scanned",
  Queued: "queued",
  Scanning: "scanning",
  Fresh: "fresh",
  Stale: "stale",
  Failed: "failed",
} as const;
export type ScanState = (typeof ScanState)[keyof typeof ScanState] | (string & {});

/** Converts `ScanState` values from (`parse`) and to (`serialize`) their JSON form. */
export const ScanStateSerializer = {
  parse(json: any): ScanState {
    return json;
  },

  serialize(value: ScanState): any {
    return value;
  },
};
