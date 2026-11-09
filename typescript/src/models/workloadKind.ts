// this file is @generated
import { decodeString } from "../decode.js";
/**
 * What kind of workload a container belongs to, as the operator's inventory
 * classifies it (label-first, then ownerRef-chain — see
 * `hf_bin_operator::domain::workload_inventory::owner`, P2a). Serialized
 * verbatim (no `rename_all`) so the wire string is the bare Rust variant
 * name, matching `ServiceLinkKind`'s own convention — the overlapping
 * variants (`ContainerApp`, `Pipeline`, `Airflow`, `Trino`, `Kafka`,
 * `ManagedPostgreSQL`, `HfKeyValueCache`) must read identically in the
 * environment-map and the workload-security views for the same resource.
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
