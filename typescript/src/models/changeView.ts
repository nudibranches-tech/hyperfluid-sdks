// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type ApplyView, ApplyViewSerializer } from "./applyView.js";
import { type Approvable, ApprovableSerializer } from "./approvable.js";
import { type BuildView, BuildViewSerializer } from "./buildView.js";
import { type Change, ChangeSerializer } from "./change.js";
import { type ChangeEventView, ChangeEventViewSerializer } from "./changeEventView.js";
import { type ItemDelta, ItemDeltaSerializer } from "./itemDelta.js";
import { type PlanScope, PlanScopeSerializer } from "./planScope.js";
import { type PlanView, PlanViewSerializer } from "./planView.js";
import { type PreviewView, PreviewViewSerializer } from "./previewView.js";
import { type ProposalView, ProposalViewSerializer } from "./proposalView.js";
import { type ReleaseRef, ReleaseRefSerializer } from "./releaseRef.js";
import { type ReleaseSummary, ReleaseSummarySerializer } from "./releaseSummary.js";
import { type RunView, RunViewSerializer } from "./runView.js";
import { type SpecFile, SpecFileSerializer } from "./specFile.js";
import { type YggApprovalView, YggApprovalViewSerializer } from "./yggApprovalView.js";
import { type YggNextAction, YggNextActionSerializer } from "./yggNextAction.js";

export interface ChangeView {
  /** Other roles' open work that can go on in parallel (S5). */
  also: YggNextAction[];
  apply?: ApplyView | null | undefined;
  approvals: YggApprovalView[];
  /** `main` has commits the branch lacks: bring the Change up to date before it merges. */
  behind: boolean;
  /**
   * What stops putting the version in use now, as `GET …/readiness` lists it: `not_in_review`,
   * `approvals_pending` and who must agree, `build_missing`, `invariant_failed: I3`… Empty once
   * Apply (or Ship) would be accepted, and for an applied or closed Change.
   */
  blockers: string[];
  build?: BuildView | null | undefined;
  canApprove: Approvable[];
  /**
   * What the Change itself holds for Apply to be offered: its Plan, its Spec and its invariants
   * (the approvals among them), whatever its Build.
   */
  canMerge: boolean;
  change: Change;
  /**
   * The Change's code fingerprint (ADR-0060 D13.4), part of what a rule approval binds to; `None`
   * once the Change is applied or closed.
   */
  codeFingerprint?: string | null | undefined;
  /** What the Change adds, modifies and removes in the Spec, by item. */
  deltas: ItemDelta[];
  /**
   * What happened to the Change, the oldest first (its activity, read-only): who did what, the
   * platform's steps and the AI's on behalf of a person.
   */
  events: ChangeEventView[];
  /** The Spec files at the head of the branch. */
  files: SpecFile[];
  /** Everything wrong in the Spec files of the branch. */
  issues: string[];
  liveIn?: ReleaseRef | null | undefined;
  next: YggNextAction;
  plan?: PlanView | null | undefined;
  /** The forge's page for the Change. */
  prUrl?: string | null | undefined;
  preview?: PreviewView | null | undefined;
  proposal?: ProposalView | null | undefined;
  release?: ReleaseSummary | null | undefined;
  /** The Builder's runs, the newest first. */
  runs: RunView[];
  scope: PlanScope | (string & {});
}

/** Converts `ChangeView` values from (`parse`) and to (`serialize`) their JSON form. */
export const ChangeViewSerializer = {
  parse(json: any, path = "$"): ChangeView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "also",
        "apply",
        "approvals",
        "behind",
        "blockers",
        "build",
        "can_approve",
        "can_merge",
        "change",
        "code_fingerprint",
        "deltas",
        "events",
        "files",
        "issues",
        "live_in",
        "next",
        "plan",
        "pr_url",
        "preview",
        "proposal",
        "release",
        "runs",
        "scope",
      ]),
      also: decodeList(json["also"], path, "also", (item: any, p: string, i: number) =>
        YggNextActionSerializer.parse(item, decodePath(p, i))
      ),
      apply:
        json["apply"] != null
          ? ApplyViewSerializer.parse(json["apply"], decodePath(path, "apply"))
          : json["apply"],
      approvals: decodeList(
        json["approvals"],
        path,
        "approvals",
        (item: any, p: string, i: number) =>
          YggApprovalViewSerializer.parse(item, decodePath(p, i))
      ),
      behind: decodeBoolean(json["behind"], path, "behind"),
      blockers: decodeList(
        json["blockers"],
        path,
        "blockers",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      build:
        json["build"] != null
          ? BuildViewSerializer.parse(json["build"], decodePath(path, "build"))
          : json["build"],
      canApprove: decodeList(
        json["can_approve"],
        path,
        "can_approve",
        (item: any, p: string, i: number) =>
          ApprovableSerializer.parse(item, decodePath(p, i))
      ),
      canMerge: decodeBoolean(json["can_merge"], path, "can_merge"),
      change: ChangeSerializer.parse(json["change"], decodePath(path, "change")),
      codeFingerprint:
        json["code_fingerprint"] != null
          ? decodeString(json["code_fingerprint"], path, "code_fingerprint")
          : json["code_fingerprint"],
      deltas: decodeList(
        json["deltas"],
        path,
        "deltas",
        (item: any, p: string, i: number) =>
          ItemDeltaSerializer.parse(item, decodePath(p, i))
      ),
      events: decodeList(
        json["events"],
        path,
        "events",
        (item: any, p: string, i: number) =>
          ChangeEventViewSerializer.parse(item, decodePath(p, i))
      ),
      files: decodeList(json["files"], path, "files", (item: any, p: string, i: number) =>
        SpecFileSerializer.parse(item, decodePath(p, i))
      ),
      issues: decodeList(
        json["issues"],
        path,
        "issues",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      liveIn:
        json["live_in"] != null
          ? ReleaseRefSerializer.parse(json["live_in"], decodePath(path, "live_in"))
          : json["live_in"],
      next: YggNextActionSerializer.parse(json["next"], decodePath(path, "next")),
      plan:
        json["plan"] != null
          ? PlanViewSerializer.parse(json["plan"], decodePath(path, "plan"))
          : json["plan"],
      prUrl:
        json["pr_url"] != null
          ? decodeString(json["pr_url"], path, "pr_url")
          : json["pr_url"],
      preview:
        json["preview"] != null
          ? PreviewViewSerializer.parse(json["preview"], decodePath(path, "preview"))
          : json["preview"],
      proposal:
        json["proposal"] != null
          ? ProposalViewSerializer.parse(json["proposal"], decodePath(path, "proposal"))
          : json["proposal"],
      release:
        json["release"] != null
          ? ReleaseSummarySerializer.parse(json["release"], decodePath(path, "release"))
          : json["release"],
      runs: decodeList(json["runs"], path, "runs", (item: any, p: string, i: number) =>
        RunViewSerializer.parse(item, decodePath(p, i))
      ),
      scope: PlanScopeSerializer.parse(json["scope"], decodePath(path, "scope")),
    };
  },

  serialize(value: ChangeView): any {
    return {
      ...extraProperties(value, [
        "also",
        "apply",
        "approvals",
        "behind",
        "blockers",
        "build",
        "canApprove",
        "canMerge",
        "change",
        "codeFingerprint",
        "deltas",
        "events",
        "files",
        "issues",
        "liveIn",
        "next",
        "plan",
        "prUrl",
        "preview",
        "proposal",
        "release",
        "runs",
        "scope",
      ]),
      also: value.also.map((item: any) => YggNextActionSerializer.serialize(item)),
      apply:
        value.apply != null ? ApplyViewSerializer.serialize(value.apply) : value.apply,
      approvals: value.approvals.map((item: any) =>
        YggApprovalViewSerializer.serialize(item)
      ),
      behind: value.behind,
      blockers: value.blockers,
      build:
        value.build != null ? BuildViewSerializer.serialize(value.build) : value.build,
      can_approve: value.canApprove.map((item: any) =>
        ApprovableSerializer.serialize(item)
      ),
      can_merge: value.canMerge,
      change: ChangeSerializer.serialize(value.change),
      code_fingerprint: value.codeFingerprint,
      deltas: value.deltas.map((item: any) => ItemDeltaSerializer.serialize(item)),
      events: value.events.map((item: any) => ChangeEventViewSerializer.serialize(item)),
      files: value.files.map((item: any) => SpecFileSerializer.serialize(item)),
      issues: value.issues,
      live_in:
        value.liveIn != null
          ? ReleaseRefSerializer.serialize(value.liveIn)
          : value.liveIn,
      next: YggNextActionSerializer.serialize(value.next),
      plan: value.plan != null ? PlanViewSerializer.serialize(value.plan) : value.plan,
      pr_url: value.prUrl,
      preview:
        value.preview != null
          ? PreviewViewSerializer.serialize(value.preview)
          : value.preview,
      proposal:
        value.proposal != null
          ? ProposalViewSerializer.serialize(value.proposal)
          : value.proposal,
      release:
        value.release != null
          ? ReleaseSummarySerializer.serialize(value.release)
          : value.release,
      runs: value.runs.map((item: any) => RunViewSerializer.serialize(item)),
      scope: PlanScopeSerializer.serialize(value.scope),
    };
  },
};
