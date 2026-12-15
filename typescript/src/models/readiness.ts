// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type Coverage, CoverageSerializer } from "./coverage.js";
import { type RuleGate, RuleGateSerializer } from "./ruleGate.js";
import { type RulesEvaluation, RulesEvaluationSerializer } from "./rulesEvaluation.js";
/** Whether a Change can be put in use now, and why not. */
export interface Readiness {
  /** What stops it: `not_in_review`, `approvals_pending`, `build_missing`, a failing invariant... */
  blockers: string[];
  /** Apply (or Ship) would be accepted now. */
  canPutInUse: boolean;
  checks: Coverage;
  evaluation: RulesEvaluation;
  gate: RuleGate;
  /**
   * The approvals still missing, as the requester reads them ("Needs the administrators: Apps
   * reachable from outside the organization are checked by the administrators.").
   */
  needs: string[];
}

/** Converts `Readiness` values from (`parse`) and to (`serialize`) their JSON form. */
export const ReadinessSerializer = {
  parse(json: any, path = "$"): Readiness {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "blockers",
        "can_put_in_use",
        "checks",
        "evaluation",
        "gate",
        "needs",
      ]),
      blockers: decodeList(
        json["blockers"],
        path,
        "blockers",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      canPutInUse: decodeBoolean(json["can_put_in_use"], path, "can_put_in_use"),
      checks: CoverageSerializer.parse(json["checks"], decodePath(path, "checks")),
      evaluation: RulesEvaluationSerializer.parse(
        json["evaluation"],
        decodePath(path, "evaluation")
      ),
      gate: RuleGateSerializer.parse(json["gate"], decodePath(path, "gate")),
      needs: decodeList(json["needs"], path, "needs", (item: any, p: string, i: number) =>
        decodeString(item, p, i)
      ),
    };
  },

  serialize(value: Readiness): any {
    return {
      ...extraProperties(value, [
        "blockers",
        "canPutInUse",
        "checks",
        "evaluation",
        "gate",
        "needs",
      ]),
      blockers: value.blockers,
      can_put_in_use: value.canPutInUse,
      checks: CoverageSerializer.serialize(value.checks),
      evaluation: RulesEvaluationSerializer.serialize(value.evaluation),
      gate: RuleGateSerializer.serialize(value.gate),
      needs: value.needs,
    };
  },
};
