// this file is @generated
import { decodeString } from "../decode.js";
/** How a run changed a file. */
export const InstructionFileStatus = {
  Added: "added",
  Modified: "modified",
  Removed: "removed",
  Renamed: "renamed",
} as const;
export type InstructionFileStatus =
  (typeof InstructionFileStatus)[keyof typeof InstructionFileStatus];

/** Converts `InstructionFileStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const InstructionFileStatusSerializer = {
  parse(json: any, path = "$"): InstructionFileStatus {
    return decodeString(json, path) as InstructionFileStatus;
  },

  serialize(value: InstructionFileStatus | (string & {})): any {
    return value;
  },
};
