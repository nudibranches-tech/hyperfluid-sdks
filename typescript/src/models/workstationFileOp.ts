// this file is @generated
import { decodeString } from "../decode.js";
/** Which IDE file operation a [`WorkstationFileAccessLog`] records. */
export const WorkstationFileOp = {
  Read: "read",
  Write: "write",
  Upload: "upload",
  Download: "download",
  Move: "move",
  Delete: "delete",
  Search: "search",
} as const;
export type WorkstationFileOp =
  (typeof WorkstationFileOp)[keyof typeof WorkstationFileOp];

/** Converts `WorkstationFileOp` values from (`parse`) and to (`serialize`) their JSON form. */
export const WorkstationFileOpSerializer = {
  parse(json: any, path = "$"): WorkstationFileOp {
    return decodeString(json, path) as WorkstationFileOp;
  },

  serialize(value: WorkstationFileOp | (string & {})): any {
    return value;
  },
};
