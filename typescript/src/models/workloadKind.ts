// this file is @generated
import { decodeString } from "../decode.js";
/**
 * What kind of workload a container belongs to. A product has the same name here as in the
 * environment map.
 */
export const WorkloadKind = {
  ContainerApp: "ContainerApp",
  AppInstance: "AppInstance",
  Pipeline: "Pipeline",
  Airflow: "Airflow",
  ComputeDock: "ComputeDock",
  DevWorkstation: "DevWorkstation",
  AiAgent: "AiAgent",
  Agent: "Agent",
  GithubRunner: "GithubRunner",
  ForgejoRunner: "ForgejoRunner",
  ModelServing: "ModelServing",
  ManagedPostgreSql: "ManagedPostgreSQL",
  HfKeyValueCache: "HfKeyValueCache",
  HfRabbitMq: "HfRabbitMq",
  Kafka: "Kafka",
  Trino: "Trino",
  Registry: "Registry",
  Platform: "Platform",
  Other: "Other",
} as const;
export type WorkloadKind = (typeof WorkloadKind)[keyof typeof WorkloadKind];

/** Converts `WorkloadKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const WorkloadKindSerializer = {
  parse(json: any, path = "$"): WorkloadKind {
    return decodeString(json, path) as WorkloadKind;
  },

  serialize(value: WorkloadKind | (string & {})): any {
    return value;
  },
};
