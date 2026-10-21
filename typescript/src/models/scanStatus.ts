// this file is @generated
import { decodeString } from "../decode.js";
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
  parse(json: any, path = "$"): ScanStatus {
    return decodeString(json, path);
  },

  serialize(value: ScanStatus): any {
    return value;
  },
};
