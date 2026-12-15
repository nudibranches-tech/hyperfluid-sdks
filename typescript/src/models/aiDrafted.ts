// this file is @generated
import { decodeString } from "../decode.js";
/**
 * An item the Builder drafted for a person's instruction (ADR-0060 D13.3): still `proposed` (it
 * waits for the person in the Change's proposal and is not in the branch yet), or `kept` (the
 * person kept it as the Builder wrote it; the mark goes once anyone rewrites the item).
 */
export const AiDrafted = {
  Proposed: "proposed",
  Kept: "kept",
} as const;
export type AiDrafted = (typeof AiDrafted)[keyof typeof AiDrafted];

/** Converts `AiDrafted` values from (`parse`) and to (`serialize`) their JSON form. */
export const AiDraftedSerializer = {
  parse(json: any, path = "$"): AiDrafted {
    return decodeString(json, path) as AiDrafted;
  },

  serialize(value: AiDrafted | (string & {})): any {
    return value;
  },
};
