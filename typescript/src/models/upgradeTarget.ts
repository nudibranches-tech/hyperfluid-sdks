// this file is @generated
import { decodeString } from "../decode.js";
/** What "Preview upgrade" upgrades. */
export const UpgradeTarget = {
  Ui: "ui",
  Template: "template",
} as const;
export type UpgradeTarget = (typeof UpgradeTarget)[keyof typeof UpgradeTarget];

/** Converts `UpgradeTarget` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpgradeTargetSerializer = {
  parse(json: any, path = "$"): UpgradeTarget {
    return decodeString(json, path) as UpgradeTarget;
  },

  serialize(value: UpgradeTarget | (string & {})): any {
    return value;
  },
};
