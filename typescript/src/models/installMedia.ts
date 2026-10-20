// this file is @generated
import { decodeString } from "../decode.js";
/** Whether an installer VM still has its installation media. */
export const InstallMedia = {
  Attached: "Attached",
  Removed: "Removed",
} as const;
export type InstallMedia =
  | (typeof InstallMedia)[keyof typeof InstallMedia]
  | (string & {});

/** Converts `InstallMedia` values from (`parse`) and to (`serialize`) their JSON form. */
export const InstallMediaSerializer = {
  parse(json: any, path = "$"): InstallMedia {
    return decodeString(json, path);
  },

  serialize(value: InstallMedia): any {
    return value;
  },
};
