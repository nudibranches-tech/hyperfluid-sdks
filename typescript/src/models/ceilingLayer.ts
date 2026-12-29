// this file is @generated
import { decodeString } from "../decode.js";
/** The layer that refuses a right or a limit above the ceiling. */
export const CeilingLayer = {
  Install: "install",
  Platform: "platform",
} as const;
export type CeilingLayer = (typeof CeilingLayer)[keyof typeof CeilingLayer];

/** Converts `CeilingLayer` values from (`parse`) and to (`serialize`) their JSON form. */
export const CeilingLayerSerializer = {
  parse(json: any, path = "$"): CeilingLayer {
    return decodeString(json, path) as CeilingLayer;
  },

  serialize(value: CeilingLayer | (string & {})): any {
    return value;
  },
};
