// this file is @generated
import { decodeString } from "../decode.js";

export const PanelKind = {
  Timeseries: "timeseries",
  Stat: "stat",
} as const;
export type PanelKind = (typeof PanelKind)[keyof typeof PanelKind] | (string & {});

/** Converts `PanelKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const PanelKindSerializer = {
  parse(json: any, path = "$"): PanelKind {
    return decodeString(json, path);
  },

  serialize(value: PanelKind): any {
    return value;
  },
};
