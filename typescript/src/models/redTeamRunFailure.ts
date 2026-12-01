// this file is @generated
import { decodeString } from "../decode.js";
/** Why a run failed: the operator's reason, or the console's own. */
export const RedTeamRunFailure = {
  InvalidRef: "invalid_ref",
  RepositoryRefused: "repository_refused",
  CredentialRefused: "credential_refused",
  CloneFailed: "clone_failed",
  RepositoryTooLarge: "repository_too_large",
  PolicyApplyFailed: "policy_apply_failed",
  ModelUnresolved: "model_unresolved",
  KeyMintFailed: "key_mint_failed",
  ModelRefused: "model_refused",
  PriorContextUndelivered: "prior_context_undelivered",
  DeadlineExceeded: "deadline_exceeded",
  PodFailed: "pod_failed",
  RunnerMissing: "runner_missing",
  BudgetExceeded: "budget_exceeded",
  BundleMissing: "bundle_missing",
  BundleTooLarge: "bundle_too_large",
  BundleRejected: "bundle_rejected",
  OrganizationSuspended: "organization_suspended",
  CrCreateFailed: "cr_create_failed",
  RunLost: "run_lost",
} as const;
export type RedTeamRunFailure =
  (typeof RedTeamRunFailure)[keyof typeof RedTeamRunFailure];

/** Converts `RedTeamRunFailure` values from (`parse`) and to (`serialize`) their JSON form. */
export const RedTeamRunFailureSerializer = {
  parse(json: any, path = "$"): RedTeamRunFailure {
    return decodeString(json, path) as RedTeamRunFailure;
  },

  serialize(value: RedTeamRunFailure | (string & {})): any {
    return value;
  },
};
