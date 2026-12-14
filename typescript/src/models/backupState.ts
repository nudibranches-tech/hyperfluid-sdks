// this file is @generated
import { decodeString } from "../decode.js";
/** Where a final backup stands. */
export const BackupState = {
  NotStarted: "not_started",
  Running: "running",
  Completed: "completed",
  Failed: "failed",
} as const;
export type BackupState = (typeof BackupState)[keyof typeof BackupState];

/** Converts `BackupState` values from (`parse`) and to (`serialize`) their JSON form. */
export const BackupStateSerializer = {
  parse(json: any, path = "$"): BackupState {
    return decodeString(json, path) as BackupState;
  },

  serialize(value: BackupState | (string & {})): any {
    return value;
  },
};
