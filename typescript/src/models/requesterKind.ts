// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Who is requesting a trial (public signup form). Stored as the matching
 * lowercase/snake_case string in `signup_requests.requester_kind` (see the
 * table's CHECK constraint) — `as_str`/`parse_str` are the single source of
 * truth for that mapping.
 */
export const RequesterKind = {
  Personal: "personal",
  Company: "company",
  PublicInstitution: "public_institution",
} as const;
export type RequesterKind = (typeof RequesterKind)[keyof typeof RequesterKind];

/** Converts `RequesterKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const RequesterKindSerializer = {
  parse(json: any, path = "$"): RequesterKind {
    return decodeString(json, path) as RequesterKind;
  },

  serialize(value: RequesterKind | (string & {})): any {
    return value;
  },
};
