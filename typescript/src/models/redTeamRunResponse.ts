// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type RedTeamIncompleteReason,
  RedTeamIncompleteReasonSerializer,
} from "./redTeamIncompleteReason.js";
import { type RedTeamLineage, RedTeamLineageSerializer } from "./redTeamLineage.js";
import {
  type RedTeamPrincipalKind,
  RedTeamPrincipalKindSerializer,
} from "./redTeamPrincipalKind.js";
import {
  type RedTeamPriorContext,
  RedTeamPriorContextSerializer,
} from "./redTeamPriorContext.js";
import { type RedTeamProfile, RedTeamProfileSerializer } from "./redTeamProfile.js";
import {
  type RedTeamRunActivityResponse,
  RedTeamRunActivityResponseSerializer,
} from "./redTeamRunActivityResponse.js";
import {
  type RedTeamRunFailure,
  RedTeamRunFailureSerializer,
} from "./redTeamRunFailure.js";
import {
  type RedTeamRunProgressResponse,
  RedTeamRunProgressResponseSerializer,
} from "./redTeamRunProgressResponse.js";
import { type RedTeamRunState, RedTeamRunStateSerializer } from "./redTeamRunState.js";
import {
  type RedTeamRunSummary,
  RedTeamRunSummarySerializer,
} from "./redTeamRunSummary.js";
import {
  type RedTeamRunTrigger,
  RedTeamRunTriggerSerializer,
} from "./redTeamRunTrigger.js";
/** One run, as `red_team:read` sees it. */
export interface RedTeamRunResponse {
  activity?: RedTeamRunActivityResponse | null | undefined;
  agentsSpent?: number | null | undefined;
  budgetRequested?: number | null | undefined;
  budgetResolved?: number | null | undefined;
  createdAt: Date;
  deadlineAt: Date;
  failureReason?: (RedTeamRunFailure | (string & {})) | null | undefined;
  finishedAt?: Date | null | undefined;
  harborId: string;
  id: string;
  imageResolved?: string | null | undefined;
  incompleteReason?: (RedTeamIncompleteReason | (string & {})) | null | undefined;
  keyRevoked: boolean;
  lineage: RedTeamLineage | (string & {});
  modelRequested?: string | null | undefined;
  modelResolved?: string | null | undefined;
  organizationId: string;
  priorContext: RedTeamPriorContext | (string & {});
  profile: RedTeamProfile | (string & {});
  progress?: RedTeamRunProgressResponse | null | undefined;
  /** Absent: the repository's tracked ref. */
  ref?: string | null | undefined;
  repositoryId: string;
  requestedBy: string;
  requestedByKind: RedTeamPrincipalKind | (string & {});
  scopeDiffBase?: string | null | undefined;
  /**
   * Empty on a re-test: its scope is the file paths of a finding record,
   * which only `red_team:findings_read` reads.
   */
  scopePaths: string[];
  skillCommit?: string | null | undefined;
  skillCommitMismatch?: boolean | null | undefined;
  /** The commit the clone step reported (hex). */
  sourceCommit?: string | null | undefined;
  startedAt?: Date | null | undefined;
  status: RedTeamRunState | (string & {});
  summary?: RedTeamRunSummary | null | undefined;
  trigger: RedTeamRunTrigger | (string & {});
}

/** Converts `RedTeamRunResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const RedTeamRunResponseSerializer = {
  parse(json: any, path = "$"): RedTeamRunResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "activity",
        "agents_spent",
        "budget_requested",
        "budget_resolved",
        "created_at",
        "deadline_at",
        "failure_reason",
        "finished_at",
        "harbor_id",
        "id",
        "image_resolved",
        "incomplete_reason",
        "key_revoked",
        "lineage",
        "model_requested",
        "model_resolved",
        "organization_id",
        "prior_context",
        "profile",
        "progress",
        "ref",
        "repository_id",
        "requested_by",
        "requested_by_kind",
        "scope_diff_base",
        "scope_paths",
        "skill_commit",
        "skill_commit_mismatch",
        "source_commit",
        "started_at",
        "status",
        "summary",
        "trigger",
      ]),
      activity:
        json["activity"] != null
          ? RedTeamRunActivityResponseSerializer.parse(
              json["activity"],
              decodePath(path, "activity")
            )
          : json["activity"],
      agentsSpent:
        json["agents_spent"] != null
          ? decodeInteger(json["agents_spent"], path, "agents_spent")
          : json["agents_spent"],
      budgetRequested:
        json["budget_requested"] != null
          ? decodeInteger(json["budget_requested"], path, "budget_requested")
          : json["budget_requested"],
      budgetResolved:
        json["budget_resolved"] != null
          ? decodeInteger(json["budget_resolved"], path, "budget_resolved")
          : json["budget_resolved"],
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      deadlineAt: decodeDateTime(json["deadline_at"], path, "deadline_at"),
      failureReason:
        json["failure_reason"] != null
          ? RedTeamRunFailureSerializer.parse(
              json["failure_reason"],
              decodePath(path, "failure_reason")
            )
          : json["failure_reason"],
      finishedAt:
        json["finished_at"] != null
          ? decodeDateTime(json["finished_at"], path, "finished_at")
          : json["finished_at"],
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      id: decodeString(json["id"], path, "id"),
      imageResolved:
        json["image_resolved"] != null
          ? decodeString(json["image_resolved"], path, "image_resolved")
          : json["image_resolved"],
      incompleteReason:
        json["incomplete_reason"] != null
          ? RedTeamIncompleteReasonSerializer.parse(
              json["incomplete_reason"],
              decodePath(path, "incomplete_reason")
            )
          : json["incomplete_reason"],
      keyRevoked: decodeBoolean(json["key_revoked"], path, "key_revoked"),
      lineage: RedTeamLineageSerializer.parse(
        json["lineage"],
        decodePath(path, "lineage")
      ),
      modelRequested:
        json["model_requested"] != null
          ? decodeString(json["model_requested"], path, "model_requested")
          : json["model_requested"],
      modelResolved:
        json["model_resolved"] != null
          ? decodeString(json["model_resolved"], path, "model_resolved")
          : json["model_resolved"],
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      priorContext: RedTeamPriorContextSerializer.parse(
        json["prior_context"],
        decodePath(path, "prior_context")
      ),
      profile: RedTeamProfileSerializer.parse(
        json["profile"],
        decodePath(path, "profile")
      ),
      progress:
        json["progress"] != null
          ? RedTeamRunProgressResponseSerializer.parse(
              json["progress"],
              decodePath(path, "progress")
            )
          : json["progress"],
      ref: json["ref"] != null ? decodeString(json["ref"], path, "ref") : json["ref"],
      repositoryId: decodeString(json["repository_id"], path, "repository_id"),
      requestedBy: decodeString(json["requested_by"], path, "requested_by"),
      requestedByKind: RedTeamPrincipalKindSerializer.parse(
        json["requested_by_kind"],
        decodePath(path, "requested_by_kind")
      ),
      scopeDiffBase:
        json["scope_diff_base"] != null
          ? decodeString(json["scope_diff_base"], path, "scope_diff_base")
          : json["scope_diff_base"],
      scopePaths: decodeList(
        json["scope_paths"],
        path,
        "scope_paths",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      skillCommit:
        json["skill_commit"] != null
          ? decodeString(json["skill_commit"], path, "skill_commit")
          : json["skill_commit"],
      skillCommitMismatch:
        json["skill_commit_mismatch"] != null
          ? decodeBoolean(json["skill_commit_mismatch"], path, "skill_commit_mismatch")
          : json["skill_commit_mismatch"],
      sourceCommit:
        json["source_commit"] != null
          ? decodeString(json["source_commit"], path, "source_commit")
          : json["source_commit"],
      startedAt:
        json["started_at"] != null
          ? decodeDateTime(json["started_at"], path, "started_at")
          : json["started_at"],
      status: RedTeamRunStateSerializer.parse(json["status"], decodePath(path, "status")),
      summary:
        json["summary"] != null
          ? RedTeamRunSummarySerializer.parse(
              json["summary"],
              decodePath(path, "summary")
            )
          : json["summary"],
      trigger: RedTeamRunTriggerSerializer.parse(
        json["trigger"],
        decodePath(path, "trigger")
      ),
    };
  },

  serialize(value: RedTeamRunResponse): any {
    return {
      ...extraProperties(value, [
        "activity",
        "agentsSpent",
        "budgetRequested",
        "budgetResolved",
        "createdAt",
        "deadlineAt",
        "failureReason",
        "finishedAt",
        "harborId",
        "id",
        "imageResolved",
        "incompleteReason",
        "keyRevoked",
        "lineage",
        "modelRequested",
        "modelResolved",
        "organizationId",
        "priorContext",
        "profile",
        "progress",
        "ref",
        "repositoryId",
        "requestedBy",
        "requestedByKind",
        "scopeDiffBase",
        "scopePaths",
        "skillCommit",
        "skillCommitMismatch",
        "sourceCommit",
        "startedAt",
        "status",
        "summary",
        "trigger",
      ]),
      activity:
        value.activity != null
          ? RedTeamRunActivityResponseSerializer.serialize(value.activity)
          : value.activity,
      agents_spent: value.agentsSpent,
      budget_requested: value.budgetRequested,
      budget_resolved: value.budgetResolved,
      created_at: value.createdAt,
      deadline_at: value.deadlineAt,
      failure_reason:
        value.failureReason != null
          ? RedTeamRunFailureSerializer.serialize(value.failureReason)
          : value.failureReason,
      finished_at: value.finishedAt,
      harbor_id: value.harborId,
      id: value.id,
      image_resolved: value.imageResolved,
      incomplete_reason:
        value.incompleteReason != null
          ? RedTeamIncompleteReasonSerializer.serialize(value.incompleteReason)
          : value.incompleteReason,
      key_revoked: value.keyRevoked,
      lineage: RedTeamLineageSerializer.serialize(value.lineage),
      model_requested: value.modelRequested,
      model_resolved: value.modelResolved,
      organization_id: value.organizationId,
      prior_context: RedTeamPriorContextSerializer.serialize(value.priorContext),
      profile: RedTeamProfileSerializer.serialize(value.profile),
      progress:
        value.progress != null
          ? RedTeamRunProgressResponseSerializer.serialize(value.progress)
          : value.progress,
      ref: value.ref,
      repository_id: value.repositoryId,
      requested_by: value.requestedBy,
      requested_by_kind: RedTeamPrincipalKindSerializer.serialize(value.requestedByKind),
      scope_diff_base: value.scopeDiffBase,
      scope_paths: value.scopePaths,
      skill_commit: value.skillCommit,
      skill_commit_mismatch: value.skillCommitMismatch,
      source_commit: value.sourceCommit,
      started_at: value.startedAt,
      status: RedTeamRunStateSerializer.serialize(value.status),
      summary:
        value.summary != null
          ? RedTeamRunSummarySerializer.serialize(value.summary)
          : value.summary,
      trigger: RedTeamRunTriggerSerializer.serialize(value.trigger),
    };
  },
};
