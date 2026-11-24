// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";

export interface RedTeamCoverageCounts {
  blocked: number;
  candidate: number;
  covered: number;
  deferred: number;
  inProgress: number;
  notApplicable: number;
  outOfScope: number;
  planned: number;
}

/** Converts `RedTeamCoverageCounts` values from (`parse`) and to (`serialize`) their JSON form. */
export const RedTeamCoverageCountsSerializer = {
  parse(json: any, path = "$"): RedTeamCoverageCounts {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "blocked",
        "candidate",
        "covered",
        "deferred",
        "in_progress",
        "not_applicable",
        "out_of_scope",
        "planned",
      ]),
      blocked: decodeInteger(json["blocked"], path, "blocked"),
      candidate: decodeInteger(json["candidate"], path, "candidate"),
      covered: decodeInteger(json["covered"], path, "covered"),
      deferred: decodeInteger(json["deferred"], path, "deferred"),
      inProgress: decodeInteger(json["in_progress"], path, "in_progress"),
      notApplicable: decodeInteger(json["not_applicable"], path, "not_applicable"),
      outOfScope: decodeInteger(json["out_of_scope"], path, "out_of_scope"),
      planned: decodeInteger(json["planned"], path, "planned"),
    };
  },

  serialize(value: RedTeamCoverageCounts): any {
    return {
      ...extraProperties(value, [
        "blocked",
        "candidate",
        "covered",
        "deferred",
        "inProgress",
        "notApplicable",
        "outOfScope",
        "planned",
      ]),
      blocked: value.blocked,
      candidate: value.candidate,
      covered: value.covered,
      deferred: value.deferred,
      in_progress: value.inProgress,
      not_applicable: value.notApplicable,
      out_of_scope: value.outOfScope,
      planned: value.planned,
    };
  },
};
