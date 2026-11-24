// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type AttemptStatus, AttemptStatusSerializer } from "./attemptStatus.js";
import { type LocalCheck, LocalCheckSerializer } from "./localCheck.js";

export interface CoverageAttempt {
  agentId: string;
  localChecks: LocalCheck[];
  reassignmentReason: string;
  resultFingerprints: string[];
  reviewedPaths: string[];
  status: AttemptStatus | (string & {});
  unresolved: string[];
  wave: number;
}

/** Converts `CoverageAttempt` values from (`parse`) and to (`serialize`) their JSON form. */
export const CoverageAttemptSerializer = {
  parse(json: any, path = "$"): CoverageAttempt {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "agent_id",
        "local_checks",
        "reassignment_reason",
        "result_fingerprints",
        "reviewed_paths",
        "status",
        "unresolved",
        "wave",
      ]),
      agentId: decodeString(json["agent_id"], path, "agent_id"),
      localChecks: decodeList(
        json["local_checks"],
        path,
        "local_checks",
        (item: any, p: string, i: number) =>
          LocalCheckSerializer.parse(item, decodePath(p, i))
      ),
      reassignmentReason: decodeString(
        json["reassignment_reason"],
        path,
        "reassignment_reason"
      ),
      resultFingerprints: decodeList(
        json["result_fingerprints"],
        path,
        "result_fingerprints",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      reviewedPaths: decodeList(
        json["reviewed_paths"],
        path,
        "reviewed_paths",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      status: AttemptStatusSerializer.parse(json["status"], decodePath(path, "status")),
      unresolved: decodeList(
        json["unresolved"],
        path,
        "unresolved",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      wave: decodeInteger(json["wave"], path, "wave"),
    };
  },

  serialize(value: CoverageAttempt): any {
    return {
      ...extraProperties(value, [
        "agentId",
        "localChecks",
        "reassignmentReason",
        "resultFingerprints",
        "reviewedPaths",
        "status",
        "unresolved",
        "wave",
      ]),
      agent_id: value.agentId,
      local_checks: value.localChecks.map((item: any) =>
        LocalCheckSerializer.serialize(item)
      ),
      reassignment_reason: value.reassignmentReason,
      result_fingerprints: value.resultFingerprints,
      reviewed_paths: value.reviewedPaths,
      status: AttemptStatusSerializer.serialize(value.status),
      unresolved: value.unresolved,
      wave: value.wave,
    };
  },
};
