// this file is @generated
import { decodeString } from "../decode.js";
/** Where an extension is, as the operator last observed it. */
export const ExtensionPhase = {
  Installing: "installing",
  Installed: "installed",
  Failed: "failed",
  Absent: "absent",
  Unmanaged: "unmanaged",
} as const;
export type ExtensionPhase = (typeof ExtensionPhase)[keyof typeof ExtensionPhase];

/** Converts `ExtensionPhase` values from (`parse`) and to (`serialize`) their JSON form. */
export const ExtensionPhaseSerializer = {
  parse(json: any, path = "$"): ExtensionPhase {
    return decodeString(json, path) as ExtensionPhase;
  },

  serialize(value: ExtensionPhase | (string & {})): any {
    return value;
  },
};
