// this file is @generated
import { decodeString } from "../decode.js";

export const CoverageStatus = {
  Planned: "planned",
  NotApplicable: "not_applicable",
  OutOfScope: "out_of_scope",
  InProgress: "in_progress",
  Covered: "covered",
  Candidate: "candidate",
  Blocked: "blocked",
  Deferred: "deferred",
} as const;
export type CoverageStatus = (typeof CoverageStatus)[keyof typeof CoverageStatus];

/** Converts `CoverageStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const CoverageStatusSerializer = {
  parse(json: any, path = "$"): CoverageStatus {
    return decodeString(json, path) as CoverageStatus;
  },

  serialize(value: CoverageStatus | (string & {})): any {
    return value;
  },
};
