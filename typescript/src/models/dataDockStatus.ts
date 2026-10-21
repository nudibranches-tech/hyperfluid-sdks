// this file is @generated
import { decodeString } from "../decode.js";

export const DataDockStatus = {
  Offline: "Offline",
  Online: "Online",
  Pending: "Pending",
  Sleeping: "Sleeping",
  Deleting: "Deleting",
  Checking: "Checking",
} as const;
export type DataDockStatus =
  | (typeof DataDockStatus)[keyof typeof DataDockStatus]
  | (string & {});

/** Converts `DataDockStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const DataDockStatusSerializer = {
  parse(json: any, path = "$"): DataDockStatus {
    return decodeString(json, path);
  },

  serialize(value: DataDockStatus): any {
    return value;
  },
};
