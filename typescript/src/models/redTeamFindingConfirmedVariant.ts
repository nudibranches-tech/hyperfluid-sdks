// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type ConfidenceAssessment,
  ConfidenceAssessmentSerializer,
} from "./confidenceAssessment.js";
import { type EvidenceItem, EvidenceItemSerializer } from "./evidenceItem.js";
import { type Execution, ExecutionSerializer } from "./execution.js";
import { type RedTeamCondition, RedTeamConditionSerializer } from "./redTeamCondition.js";
import { type Remediation, RemediationSerializer } from "./remediation.js";
import {
  type SeverityAssessment,
  SeverityAssessmentSerializer,
} from "./severityAssessment.js";
import { type TraceStep, TraceStepSerializer } from "./traceStep.js";

export interface RedTeamFindingConfirmedVariant {
  conditions: RedTeamCondition[];
  confidence: ConfidenceAssessment;
  description: string;
  evidence: EvidenceItem[];
  execution: Execution;
  fingerprint: string;
  intendedBehavior: string;
  remediation: Remediation;
  rootCause: string;
  severity: SeverityAssessment;
  title: string;
  trace: TraceStep[];
  verdict: "confirmed";
}

/** Converts `RedTeamFindingConfirmedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const RedTeamFindingConfirmedVariantSerializer = {
  parse(json: any, path = "$"): RedTeamFindingConfirmedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "conditions",
        "confidence",
        "description",
        "evidence",
        "execution",
        "fingerprint",
        "intended_behavior",
        "remediation",
        "root_cause",
        "severity",
        "title",
        "trace",
        "verdict",
      ]),
      conditions: decodeList(
        json["conditions"],
        path,
        "conditions",
        (item: any, p: string, i: number) =>
          RedTeamConditionSerializer.parse(item, decodePath(p, i))
      ),
      confidence: ConfidenceAssessmentSerializer.parse(
        json["confidence"],
        decodePath(path, "confidence")
      ),
      description: decodeString(json["description"], path, "description"),
      evidence: decodeList(
        json["evidence"],
        path,
        "evidence",
        (item: any, p: string, i: number) =>
          EvidenceItemSerializer.parse(item, decodePath(p, i))
      ),
      execution: ExecutionSerializer.parse(
        json["execution"],
        decodePath(path, "execution")
      ),
      fingerprint: decodeString(json["fingerprint"], path, "fingerprint"),
      intendedBehavior: decodeString(
        json["intended_behavior"],
        path,
        "intended_behavior"
      ),
      remediation: RemediationSerializer.parse(
        json["remediation"],
        decodePath(path, "remediation")
      ),
      rootCause: decodeString(json["root_cause"], path, "root_cause"),
      severity: SeverityAssessmentSerializer.parse(
        json["severity"],
        decodePath(path, "severity")
      ),
      title: decodeString(json["title"], path, "title"),
      trace: decodeList(json["trace"], path, "trace", (item: any, p: string, i: number) =>
        TraceStepSerializer.parse(item, decodePath(p, i))
      ),
      verdict:
        json["verdict"] != null
          ? (decodeString(json["verdict"], path, "verdict") as "confirmed")
          : "confirmed",
    };
  },

  serialize(value: RedTeamFindingConfirmedVariant): any {
    return {
      ...extraProperties(value, [
        "conditions",
        "confidence",
        "description",
        "evidence",
        "execution",
        "fingerprint",
        "intendedBehavior",
        "remediation",
        "rootCause",
        "severity",
        "title",
        "trace",
        "verdict",
      ]),
      conditions: value.conditions.map((item: any) =>
        RedTeamConditionSerializer.serialize(item)
      ),
      confidence: ConfidenceAssessmentSerializer.serialize(value.confidence),
      description: value.description,
      evidence: value.evidence.map((item: any) => EvidenceItemSerializer.serialize(item)),
      execution: ExecutionSerializer.serialize(value.execution),
      fingerprint: value.fingerprint,
      intended_behavior: value.intendedBehavior,
      remediation: RemediationSerializer.serialize(value.remediation),
      root_cause: value.rootCause,
      severity: SeverityAssessmentSerializer.serialize(value.severity),
      title: value.title,
      trace: value.trace.map((item: any) => TraceStepSerializer.serialize(item)),
      verdict: value.verdict ?? "confirmed",
    };
  },
};
