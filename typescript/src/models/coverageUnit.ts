// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type CanonicalRefs, CanonicalRefsSerializer } from "./canonicalRefs.js";
import { type CoverageAttempt, CoverageAttemptSerializer } from "./coverageAttempt.js";
import { type CoverageStatus, CoverageStatusSerializer } from "./coverageStatus.js";
import { type ExcludedBlock, ExcludedBlockSerializer } from "./excludedBlock.js";
import { type LocalCheck, LocalCheckSerializer } from "./localCheck.js";
import { type PriorStatus, PriorStatusSerializer } from "./priorStatus.js";

export interface CoverageUnit {
  /** Required, `null` when unassigned. */
  agentId?: string | null | undefined;
  attackClass: string;
  attempts: CoverageAttempt[];
  boundary: string;
  canonicalRefs: CanonicalRefs;
  coverageId: string;
  excludedBlocks: ExcludedBlock[];
  /** The parent's bookkeeping of hunter hardening notes (`HUNTING.md`). */
  hardening?: string[] | null | undefined;
  lifecycle?: string | null | undefined;
  localChecks: LocalCheck[];
  /** Required, `null` when no ordinary block applies. */
  ordinaryAttackClassBlock?: string | null | undefined;
  priorStatus: PriorStatus | (string & {});
  resultFingerprints: string[];
  reviewedPaths: string[];
  selectedCompanionBlocks: string[];
  startingPaths: string[];
  status: CoverageStatus | (string & {});
  subsystem: string;
  surface: string;
  unresolved: string[];
  wave: number;
}

/** Converts `CoverageUnit` values from (`parse`) and to (`serialize`) their JSON form. */
export const CoverageUnitSerializer = {
  parse(json: any, path = "$"): CoverageUnit {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "agent_id",
        "attack_class",
        "attempts",
        "boundary",
        "canonical_refs",
        "coverage_id",
        "excluded_blocks",
        "hardening",
        "lifecycle",
        "local_checks",
        "ordinary_attack_class_block",
        "prior_status",
        "result_fingerprints",
        "reviewed_paths",
        "selected_companion_blocks",
        "starting_paths",
        "status",
        "subsystem",
        "surface",
        "unresolved",
        "wave",
      ]),
      agentId:
        json["agent_id"] != null
          ? decodeString(json["agent_id"], path, "agent_id")
          : json["agent_id"],
      attackClass: decodeString(json["attack_class"], path, "attack_class"),
      attempts: decodeList(
        json["attempts"],
        path,
        "attempts",
        (item: any, p: string, i: number) =>
          CoverageAttemptSerializer.parse(item, decodePath(p, i))
      ),
      boundary: decodeString(json["boundary"], path, "boundary"),
      canonicalRefs: CanonicalRefsSerializer.parse(
        json["canonical_refs"],
        decodePath(path, "canonical_refs")
      ),
      coverageId: decodeString(json["coverage_id"], path, "coverage_id"),
      excludedBlocks: decodeList(
        json["excluded_blocks"],
        path,
        "excluded_blocks",
        (item: any, p: string, i: number) =>
          ExcludedBlockSerializer.parse(item, decodePath(p, i))
      ),
      hardening:
        json["hardening"] != null
          ? decodeList(
              json["hardening"],
              path,
              "hardening",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : json["hardening"],
      lifecycle:
        json["lifecycle"] != null
          ? decodeString(json["lifecycle"], path, "lifecycle")
          : json["lifecycle"],
      localChecks: decodeList(
        json["local_checks"],
        path,
        "local_checks",
        (item: any, p: string, i: number) =>
          LocalCheckSerializer.parse(item, decodePath(p, i))
      ),
      ordinaryAttackClassBlock:
        json["ordinary_attack_class_block"] != null
          ? decodeString(
              json["ordinary_attack_class_block"],
              path,
              "ordinary_attack_class_block"
            )
          : json["ordinary_attack_class_block"],
      priorStatus: PriorStatusSerializer.parse(
        json["prior_status"],
        decodePath(path, "prior_status")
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
      selectedCompanionBlocks: decodeList(
        json["selected_companion_blocks"],
        path,
        "selected_companion_blocks",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      startingPaths: decodeList(
        json["starting_paths"],
        path,
        "starting_paths",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      status: CoverageStatusSerializer.parse(json["status"], decodePath(path, "status")),
      subsystem: decodeString(json["subsystem"], path, "subsystem"),
      surface: decodeString(json["surface"], path, "surface"),
      unresolved: decodeList(
        json["unresolved"],
        path,
        "unresolved",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      wave: decodeInteger(json["wave"], path, "wave"),
    };
  },

  serialize(value: CoverageUnit): any {
    return {
      ...extraProperties(value, [
        "agentId",
        "attackClass",
        "attempts",
        "boundary",
        "canonicalRefs",
        "coverageId",
        "excludedBlocks",
        "hardening",
        "lifecycle",
        "localChecks",
        "ordinaryAttackClassBlock",
        "priorStatus",
        "resultFingerprints",
        "reviewedPaths",
        "selectedCompanionBlocks",
        "startingPaths",
        "status",
        "subsystem",
        "surface",
        "unresolved",
        "wave",
      ]),
      agent_id: value.agentId,
      attack_class: value.attackClass,
      attempts: value.attempts.map((item: any) =>
        CoverageAttemptSerializer.serialize(item)
      ),
      boundary: value.boundary,
      canonical_refs: CanonicalRefsSerializer.serialize(value.canonicalRefs),
      coverage_id: value.coverageId,
      excluded_blocks: value.excludedBlocks.map((item: any) =>
        ExcludedBlockSerializer.serialize(item)
      ),
      hardening: value.hardening,
      lifecycle: value.lifecycle,
      local_checks: value.localChecks.map((item: any) =>
        LocalCheckSerializer.serialize(item)
      ),
      ordinary_attack_class_block: value.ordinaryAttackClassBlock,
      prior_status: PriorStatusSerializer.serialize(value.priorStatus),
      result_fingerprints: value.resultFingerprints,
      reviewed_paths: value.reviewedPaths,
      selected_companion_blocks: value.selectedCompanionBlocks,
      starting_paths: value.startingPaths,
      status: CoverageStatusSerializer.serialize(value.status),
      subsystem: value.subsystem,
      surface: value.surface,
      unresolved: value.unresolved,
      wave: value.wave,
    };
  },
};
