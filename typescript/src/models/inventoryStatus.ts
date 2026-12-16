// this file is @generated
import { decodeString } from "../decode.js";
/**
 * The five states every product's own phase words fold into
 * (`inventory_status` in the database).
 */
export const InventoryStatus = {
  Running: "running",
  InProgress: "in_progress",
  Failing: "failing",
  Stopped: "stopped",
  Unknown: "unknown",
} as const;
export type InventoryStatus = (typeof InventoryStatus)[keyof typeof InventoryStatus];

/** Converts `InventoryStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const InventoryStatusSerializer = {
  parse(json: any, path = "$"): InventoryStatus {
    return decodeString(json, path) as InventoryStatus;
  },

  serialize(value: InventoryStatus | (string & {})): any {
    return value;
  },
};
