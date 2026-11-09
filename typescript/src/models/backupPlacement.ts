// this file is @generated
import { decodeString } from "../decode.js";
/** Who chooses a database's backup target when `backupTarget` names none. */
export const BackupPlacement = {
  Platform: "platform",
} as const;
export type BackupPlacement = (typeof BackupPlacement)[keyof typeof BackupPlacement];

/** Converts `BackupPlacement` values from (`parse`) and to (`serialize`) their JSON form. */
export const BackupPlacementSerializer = {
  parse(json: any, path = "$"): BackupPlacement {
    return decodeString(json, path) as BackupPlacement;
  },

  serialize(value: BackupPlacement | (string & {})): any {
    return value;
  },
};
