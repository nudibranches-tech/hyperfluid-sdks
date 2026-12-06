// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Why a run ended `Failed` (§1.9). Stored on the console row as
 * `failure_reason`, and the key of the console's `failure.<reason>` copy.
 */
export const HelmConversionRunFailureReason = {
  InvalidRef: "invalid_ref",
  InvalidChartPath: "invalid_chart_path",
  CloneFailed: "clone_failed",
  CloneAuthFailed: "clone_auth_failed",
  RepositoryTooLarge: "repository_too_large",
  ChartNotFound: "chart_not_found",
  ChartDependenciesMissing: "chart_dependencies_missing",
  RenderFailed: "render_failed",
  ModelUnresolved: "model_unresolved",
  ModelRefused: "model_refused",
  InferenceKeyUnreadable: "inference_key_unreadable",
  KeyMintFailed: "key_mint_failed",
  PolicyApplyFailed: "policy_apply_failed",
  EngineFailed: "engine_failed",
  TokenBudgetExhausted: "token_budget_exhausted",
  DeadlineExceeded: "deadline_exceeded",
  BundleMissing: "bundle_missing",
  BundleInvalid: "bundle_invalid",
  ValidationFailed: "validation_failed",
  ConsentWithdrawn: "consent_withdrawn",
  Swept: "swept",
  OrganizationSuspended: "organization_suspended",
} as const;
export type HelmConversionRunFailureReason =
  (typeof HelmConversionRunFailureReason)[keyof typeof HelmConversionRunFailureReason];

/** Converts `HelmConversionRunFailureReason` values from (`parse`) and to (`serialize`) their JSON form. */
export const HelmConversionRunFailureReasonSerializer = {
  parse(json: any, path = "$"): HelmConversionRunFailureReason {
    return decodeString(json, path) as HelmConversionRunFailureReason;
  },

  serialize(value: HelmConversionRunFailureReason | (string & {})): any {
    return value;
  },
};
