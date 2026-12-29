// this file is @generated
import { decodeString } from "../decode.js";
/** What happened to an egress list. */
export const EgressListAction = {
  Created: "created",
  Updated: "updated",
  Deleted: "deleted",
} as const;
export type EgressListAction = (typeof EgressListAction)[keyof typeof EgressListAction];

/** Converts `EgressListAction` values from (`parse`) and to (`serialize`) their JSON form. */
export const EgressListActionSerializer = {
  parse(json: any, path = "$"): EgressListAction {
    return decodeString(json, path) as EgressListAction;
  },

  serialize(value: EgressListAction | (string & {})): any {
    return value;
  },
};
