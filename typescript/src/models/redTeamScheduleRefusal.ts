// this file is @generated
import { decodeString } from "../decode.js";
/** Why a fire did not start a run: a closed code, stored as is and served. */
export const RedTeamScheduleRefusal = {
  OwnerLostPermission: "owner_lost_permission",
  FeatureDisabled: "feature_disabled",
  RuleRefused: "rule_refused",
  QuotaExceeded: "quota_exceeded",
  ConcurrencyLimit: "concurrency_limit",
  RunInFlight: "run_in_flight",
  InvalidRequest: "invalid_request",
  RepositoryMissing: "repository_missing",
  InternalError: "internal_error",
  OrganizationSuspended: "organization_suspended",
} as const;
export type RedTeamScheduleRefusal =
  (typeof RedTeamScheduleRefusal)[keyof typeof RedTeamScheduleRefusal];

/** Converts `RedTeamScheduleRefusal` values from (`parse`) and to (`serialize`) their JSON form. */
export const RedTeamScheduleRefusalSerializer = {
  parse(json: any, path = "$"): RedTeamScheduleRefusal {
    return decodeString(json, path) as RedTeamScheduleRefusal;
  },

  serialize(value: RedTeamScheduleRefusal | (string & {})): any {
    return value;
  },
};
