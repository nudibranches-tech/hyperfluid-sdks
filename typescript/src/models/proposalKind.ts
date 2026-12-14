// this file is @generated
import { decodeString } from "../decode.js";
/**
 * What a proposal is about: the Spec's behaviour, or how its Screens look, are laid out, flow and
 * read (UX revision 9.6, W4-7).
 */
export const ProposalKind = {
  Spec: "spec",
  Screen: "screen",
} as const;
export type ProposalKind = (typeof ProposalKind)[keyof typeof ProposalKind];

/** Converts `ProposalKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const ProposalKindSerializer = {
  parse(json: any, path = "$"): ProposalKind {
    return decodeString(json, path) as ProposalKind;
  },

  serialize(value: ProposalKind | (string & {})): any {
    return value;
  },
};
