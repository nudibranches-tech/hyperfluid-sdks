// this file is @generated
import { extraProperties } from "../json.js";
/** Result of evaluating a single contextual restriction. */
export interface RestrictionEvaluationResult {
  /** Human-readable explanation. */
  reason?: string | null | undefined;
  restrictionId: string;
  restrictionName: string;
  /** Whether the user satisfied the requirement. */
  satisfied: boolean;
  /** Whether the restriction was triggered (data matched selector). */
  triggered: boolean;
}

/** Converts `RestrictionEvaluationResult` values from (`parse`) and to (`serialize`) their JSON form. */
export const RestrictionEvaluationResultSerializer = {
  parse(json: any): RestrictionEvaluationResult {
    return {
      ...extraProperties(json, [
        "reason",
        "restriction_id",
        "restriction_name",
        "satisfied",
        "triggered",
      ]),
      reason: json["reason"],
      restrictionId: json["restriction_id"],
      restrictionName: json["restriction_name"],
      satisfied: json["satisfied"],
      triggered: json["triggered"],
    };
  },

  serialize(value: RestrictionEvaluationResult): any {
    return {
      ...extraProperties(value, [
        "reason",
        "restrictionId",
        "restrictionName",
        "satisfied",
        "triggered",
      ]),
      reason: value.reason,
      restriction_id: value.restrictionId,
      restriction_name: value.restrictionName,
      satisfied: value.satisfied,
      triggered: value.triggered,
    };
  },
};
