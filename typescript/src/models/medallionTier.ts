// this file is @generated
import { decodeString } from "../decode.js";
/** Medallion architecture tiers for data lake house governance */
export const MedallionTier = {
  Bronze: "bronze",
  Silver: "silver",
  Gold: "gold",
} as const;
export type MedallionTier = (typeof MedallionTier)[keyof typeof MedallionTier];

/** Converts `MedallionTier` values from (`parse`) and to (`serialize`) their JSON form. */
export const MedallionTierSerializer = {
  parse(json: any, path = "$"): MedallionTier {
    return decodeString(json, path) as MedallionTier;
  },

  serialize(value: MedallionTier | (string & {})): any {
    return value;
  },
};
