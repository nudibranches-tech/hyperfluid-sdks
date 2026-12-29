// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Which monitoring target family a rule watches. One variant per
 * `MonitoringTarget`, because that is what decides how `resource_ref` is
 * resolved into a live target at evaluation time.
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
  StreamConnector: "stream_connector",
  FlinkDeployment: "flink_deployment",
  KafkaReplication: "kafka_replication",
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
