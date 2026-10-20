// this file is @generated
import { decodeString } from "../decode.js";
/** Medallion architecture tiers for data lake house governance */
export const MedallionTier = {
  Bronze: "bronze",
  Silver: "silver",
  Gold: "gold",
} as const;
export type MedallionTier =
  | (typeof MedallionTier)[keyof typeof MedallionTier]
  | (string & {});

/** Converts `MedallionTier` values from (`parse`) and to (`serialize`) their JSON form. */
export const MedallionTierSerializer = {
  parse(json: any, path = "$"): MedallionTier {
    return decodeString(json, path);
  },

  serialize(value: MedallionTier): any {
    return value;
  },
};
