// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type EvidenceItem, EvidenceItemSerializer } from "./evidenceItem.js";
import { type TraceStep, TraceStepSerializer } from "./traceStep.js";
import { type ValidationPlan, ValidationPlanSerializer } from "./validationPlan.js";

export interface RedTeamFindingNeedsValidationVariant {
  blockers: string[];
  claimedRootCause: string;
  description: string;
  evidence: EvidenceItem[];
  fingerprint: string;
  title: string;
  trace: TraceStep[];
  validationPlan: ValidationPlan;
  verdict: "needs_validation";
}

/** Converts `RedTeamFindingNeedsValidationVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const RedTeamFindingNeedsValidationVariantSerializer = {
  parse(json: any, path = "$"): RedTeamFindingNeedsValidationVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "blockers",
        "claimed_root_cause",
        "description",
        "evidence",
        "fingerprint",
        "title",
        "trace",
        "validation_plan",
        "verdict",
      ]),
      blockers: decodeList(
        json["blockers"],
        path,
        "blockers",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      claimedRootCause: decodeString(
        json["claimed_root_cause"],
        path,
        "claimed_root_cause"
      ),
      description: decodeString(json["description"], path, "description"),
      evidence: decodeList(
        json["evidence"],
        path,
        "evidence",
        (item: any, p: string, i: number) =>
          EvidenceItemSerializer.parse(item, decodePath(p, i))
      ),
      fingerprint: decodeString(json["fingerprint"], path, "fingerprint"),
      title: decodeString(json["title"], path, "title"),
      trace: decodeList(json["trace"], path, "trace", (item: any, p: string, i: number) =>
        TraceStepSerializer.parse(item, decodePath(p, i))
      ),
      validationPlan: ValidationPlanSerializer.parse(
        json["validation_plan"],
        decodePath(path, "validation_plan")
      ),
      verdict:
        json["verdict"] != null
          ? (decodeString(json["verdict"], path, "verdict") as "needs_validation")
          : "needs_validation",
    };
  },

  serialize(value: RedTeamFindingNeedsValidationVariant): any {
    return {
      ...extraProperties(value, [
        "blockers",
        "claimedRootCause",
        "description",
        "evidence",
        "fingerprint",
        "title",
        "trace",
        "validationPlan",
        "verdict",
      ]),
      blockers: value.blockers,
      claimed_root_cause: value.claimedRootCause,
      description: value.description,
      evidence: value.evidence.map((item: any) => EvidenceItemSerializer.serialize(item)),
      fingerprint: value.fingerprint,
      title: value.title,
      trace: value.trace.map((item: any) => TraceStepSerializer.serialize(item)),
      validation_plan: ValidationPlanSerializer.serialize(value.validationPlan),
      verdict: value.verdict ?? "needs_validation",
    };
  },
};
