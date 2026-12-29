// this file is @generated
import { decodeString } from "../decode.js";
/** What chose the group: the workload's own spec, or one of the defaults. */
export const PlacementSource = {
  Explicit: "Explicit",
  HarborDefault: "HarborDefault",
  OrganizationDefault: "OrganizationDefault",
  PlatformDefault: "PlatformDefault",
  NoDefault: "NoDefault",
} as const;
export type PlacementSource = (typeof PlacementSource)[keyof typeof PlacementSource];

/** Converts `PlacementSource` values from (`parse`) and to (`serialize`) their JSON form. */
export const PlacementSourceSerializer = {
  parse(json: any, path = "$"): PlacementSource {
    return decodeString(json, path) as PlacementSource;
  },

  serialize(value: PlacementSource | (string & {})): any {
    return value;
  },
};
