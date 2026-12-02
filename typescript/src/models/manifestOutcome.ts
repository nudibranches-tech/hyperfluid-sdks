// this file is @generated
import { decodeString } from "../decode.js";
/** What happened to one document. */
export const ManifestOutcome = {
  Created: "created",
  Exists: "exists",
  WouldCreate: "would_create",
  Refused: "refused",
} as const;
export type ManifestOutcome = (typeof ManifestOutcome)[keyof typeof ManifestOutcome];

/** Converts `ManifestOutcome` values from (`parse`) and to (`serialize`) their JSON form. */
export const ManifestOutcomeSerializer = {
  parse(json: any, path = "$"): ManifestOutcome {
    return decodeString(json, path) as ManifestOutcome;
  },

  serialize(value: ManifestOutcome | (string & {})): any {
    return value;
  },
};
