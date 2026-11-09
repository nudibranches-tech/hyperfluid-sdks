// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Which monitoring target family a rule watches. One variant per
 * `MonitoringTarget`, because that is what decides how `resource_ref` is
 * resolved into a live target at evaluation time.
 *
 * ## `resource_ref` spellings
 * Every kind but one stores a single identifier: a resource UUID, or — for
 * [`ResourceKind::Model`] — the ISVC name (its namespace is derived from the
 * org itself). [`ResourceKind::GithubRunnerPool`] is the exception and stores
 * `"{harbor_id}/{pool_name}"`, because a CI Farm pool has no row and no id of
 * its own: it is keyed by the harbor that owns it plus its `metadata.name`,
 * and the pool name alone is not unique across an org's harbors.
 */
export const ResourceKind = {
  Postgres: "postgres",
  Model: "model",
  ContainerApp: "container_app",
  Trino: "trino",
  Kafka: "kafka",
  HfKeyValueCache: "hf_key_value_cache",
  HfRabbitmq: "hf_rabbitmq",
  DevWorkstation: "dev_workstation",
  GithubRunnerPool: "github_runner_pool",
  ScheduledQuery: "scheduled_query",
} as const;
export type ResourceKind = (typeof ResourceKind)[keyof typeof ResourceKind];

/** Converts `ResourceKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const ResourceKindSerializer = {
  parse(json: any, path = "$"): ResourceKind {
    return decodeString(json, path) as ResourceKind;
  },

  serialize(value: ResourceKind | (string & {})): any {
    return value;
  },
};
