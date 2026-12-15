// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Sortable columns of the access inventory. No `sort` keeps the default
 * order: by principal, then each principal's lines as they are read. That
 * default compares names case-sensitively, while `principal` compares them
 * case-insensitively, so the two can differ where only the case of a name's
 * first letters tells principals apart.
 *
 * The server does not know the screen's translated labels, so the columns
 * whose cell is a sentence sort on what the sentence is built from: `what` on
 * the role's name or the permission key, `through` and `origin` on their
 * kind. Empty values (an organization-wide line under `where`, access without
 * an end under `until`, an unrecorded date or origin) come last in both
 * directions.
 */
export const AccessInventorySort = {
  Principal: "principal",
  What: "what",
  Where: "where",
  Through: "through",
  Origin: "origin",
  Until: "until",
  Created: "created",
} as const;
export type AccessInventorySort =
  (typeof AccessInventorySort)[keyof typeof AccessInventorySort];

/** Converts `AccessInventorySort` values from (`parse`) and to (`serialize`) their JSON form. */
export const AccessInventorySortSerializer = {
  parse(json: any, path = "$"): AccessInventorySort {
    return decodeString(json, path) as AccessInventorySort;
  },

  serialize(value: AccessInventorySort | (string & {})): any {
    return value;
  },
};
