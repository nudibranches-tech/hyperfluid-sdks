// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Status of an item: `Accepted` when the organization's and the environment's lists both hold it,
 * `Proposed` otherwise. Only `Accepted` items are open.
 */
export const ItemStatus = {
  Accepted: "Accepted",
  Proposed: "Proposed",
} as const;
export type ItemStatus = (typeof ItemStatus)[keyof typeof ItemStatus];

/** Converts `ItemStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const ItemStatusSerializer = {
  parse(json: any, path = "$"): ItemStatus {
    return decodeString(json, path) as ItemStatus;
  },

  serialize(value: ItemStatus | (string & {})): any {
    return value;
  },
};
