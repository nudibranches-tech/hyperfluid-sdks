// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type EvidenceItem, EvidenceItemSerializer } from "./evidenceItem.js";
import { type TraceStep, TraceStepSerializer } from "./traceStep.js";

export interface RedTeamFindingRejectedVariant {
  claimedRootCause: string;
  description: string;
  evidence: EvidenceItem[];
  fingerprint: string;
  reason: string;
  title: string;
  trace: TraceStep[];
  verdict: "rejected";
}

/** Converts `RedTeamFindingRejectedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const RedTeamFindingRejectedVariantSerializer = {
  parse(json: any, path = "$"): RedTeamFindingRejectedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "claimed_root_cause",
        "description",
        "evidence",
        "fingerprint",
        "reason",
        "title",
        "trace",
        "verdict",
      ]),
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
      reason: decodeString(json["reason"], path, "reason"),
      title: decodeString(json["title"], path, "title"),
      trace: decodeList(json["trace"], path, "trace", (item: any, p: string, i: number) =>
        TraceStepSerializer.parse(item, decodePath(p, i))
      ),
      verdict:
        json["verdict"] != null
          ? (decodeString(json["verdict"], path, "verdict") as "rejected")
          : "rejected",
    };
  },

  serialize(value: RedTeamFindingRejectedVariant): any {
    return {
      ...extraProperties(value, [
        "claimedRootCause",
        "description",
        "evidence",
        "fingerprint",
        "reason",
        "title",
        "trace",
        "verdict",
      ]),
      claimed_root_cause: value.claimedRootCause,
      description: value.description,
      evidence: value.evidence.map((item: any) => EvidenceItemSerializer.serialize(item)),
      fingerprint: value.fingerprint,
      reason: value.reason,
      title: value.title,
      trace: value.trace.map((item: any) => TraceStepSerializer.serialize(item)),
      verdict: value.verdict ?? "rejected",
    };
  },
};
