// this file is @generated
/**
 * Predefined resource tiers for the Airflow api-server/scheduler/dag-processor/
 * triggerer pods. Memory request and limit are always equal. Near-clone of the
 * Dagster webserver/daemon `NodeTier` (`handlers::dagsters::create_crd`)
 * — kept as its own type rather than shared because it is independently
 * user-facing API surface for a different resource family (same precedent as
 * `handlers::managed_postgresqls::tier::NodeTier` coexisting with Dagster's).
 *
 * The catalogue starts at `Micro`, one tier above Dagster's: there is no
 * `Nano`. 512Mi cannot hold an Airflow 3 triggerer, which pairs an asyncio
 * loop with its own uvicorn log server and settles at ~620Mi *idle, with zero
 * DAGs loaded* (measured against a 1Gi limit; under a 512Mi one it was simply
 * OOMKilled on the way there, at ~490Mi). Every environment created at Nano
 * with `triggerer_enabled` (the default) therefore crash-looped from birth —
 * the tier could never schedule, so it was removed rather than documented as
 * a trap. Keep the smallest tier clear of the triggerer's idle floor when
 * revising these numbers.
 *
 * Published as `AirflowNodeTier`, not `NodeTier`: Dagster
 * (`handlers::dagsters::create_crd`) and ManagedPostgreSQL
 * (`handlers::managed_postgresqls::tier`) each declare an enum of that same
 * name, and utoipa keys `components.schemas` by the type's short name — so
 * the three silently collapsed into one schema and Dagster's won. That was
 * invisible while all three listed the same variants; dropping `Nano` here
 * makes it load-bearing, because the shared schema would otherwise keep
 * advertising a tier this endpoint now rejects with a 422.
 */
export const AirflowNodeTier = {
  Micro: "micro",
  Small: "small",
  Medium: "medium",
  Large: "large",
} as const;
export type AirflowNodeTier =
  | (typeof AirflowNodeTier)[keyof typeof AirflowNodeTier]
  | (string & {});

/** Converts `AirflowNodeTier` values from (`parse`) and to (`serialize`) their JSON form. */
export const AirflowNodeTierSerializer = {
  parse(json: any): AirflowNodeTier {
    return json;
  },

  serialize(value: AirflowNodeTier): any {
    return value;
  },
};
