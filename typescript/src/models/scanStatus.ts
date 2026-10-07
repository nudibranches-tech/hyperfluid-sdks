// this file is @generated
/**
 * Lifecycle of an image scan row (DB `scan_status` ENUM). Mirrors the
 * `registry_role` mapping pattern (`sqlx::Type` + `#[sqlx(type_name = ...)]`).
 */
export const ScanStatus = {
  Pending: "pending",
  Running: "running",
  Succeeded: "succeeded",
  Failed: "failed",
} as const;
export type ScanStatus = (typeof ScanStatus)[keyof typeof ScanStatus] | (string & {});

/** Converts `ScanStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const ScanStatusSerializer = {
  parse(json: any): ScanStatus {
    return json;
  },

  serialize(value: ScanStatus): any {
    return value;
  },
};
