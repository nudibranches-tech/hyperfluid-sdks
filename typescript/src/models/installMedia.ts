// this file is @generated
import { decodeString } from "../decode.js";
/** Whether an installer VM still has its installation media. */
export const InstallMedia = {
  Attached: "Attached",
  Removed: "Removed",
} as const;
export type InstallMedia = (typeof InstallMedia)[keyof typeof InstallMedia];

/** Converts `InstallMedia` values from (`parse`) and to (`serialize`) their JSON form. */
export const InstallMediaSerializer = {
  parse(json: any, path = "$"): InstallMedia {
    return decodeString(json, path) as InstallMedia;
  },

  serialize(value: InstallMedia | (string & {})): any {
    return value;
  },
};
