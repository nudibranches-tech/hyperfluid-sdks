// this file is @generated
import { decodeString } from "../decode.js";
/** Decided at admission and stored (D9). */
export const RedTeamLineage = {
  Tracked: "tracked",
  AdHoc: "ad_hoc",
} as const;
export type RedTeamLineage = (typeof RedTeamLineage)[keyof typeof RedTeamLineage];

/** Converts `RedTeamLineage` values from (`parse`) and to (`serialize`) their JSON form. */
export const RedTeamLineageSerializer = {
  parse(json: any, path = "$"): RedTeamLineage {
    return decodeString(json, path) as RedTeamLineage;
  },

  serialize(value: RedTeamLineage | (string & {})): any {
    return value;
  },
};
