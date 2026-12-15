// this file is @generated
import { decodeString } from "../decode.js";
/** The next step of a Change, in the order they are tried. */
export const NextStep = {
  Describe: "describe",
  FixSpec: "fix_spec",
  ResolveConflict: "resolve_conflict",
  Plan: "plan",
  UpdatePlan: "update_plan",
  Build: "build",
  WaitRun: "wait_run",
  WaitBuild: "wait_build",
  FixBuild: "fix_build",
  WaitPreview: "wait_preview",
  FixPreview: "fix_preview",
  FixChecks: "fix_checks",
  Submit: "submit",
  Review: "review",
  Apply: "apply",
  WaitApply: "wait_apply",
  Release: "release",
  Stage: "stage",
  SignOff: "sign_off",
  Promote: "promote",
  Done: "done",
  ReviewProposals: "review_proposals",
  WriteNeeds: "write_needs",
} as const;
export type NextStep = (typeof NextStep)[keyof typeof NextStep];

/** Converts `NextStep` values from (`parse`) and to (`serialize`) their JSON form. */
export const NextStepSerializer = {
  parse(json: any, path = "$"): NextStep {
    return decodeString(json, path) as NextStep;
  },

  serialize(value: NextStep | (string & {})): any {
    return value;
  },
};
