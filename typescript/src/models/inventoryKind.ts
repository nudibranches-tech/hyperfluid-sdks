// this file is @generated
import { decodeString } from "../decode.js";

export const InventoryKind = {
  ContainerApp: "container_app",
  ManagedPostgresql: "managed_postgresql",
  Kafka: "kafka",
  KvCache: "kv_cache",
  Rabbitmq: "rabbitmq",
  VirtualMachine: "virtual_machine",
  Volume: "volume",
  Airflow: "airflow",
  Nextflow: "nextflow",
  AppInstance: "app_instance",
  ComputeDock: "compute_dock",
  BackupTarget: "backup_target",
  SqlEngine: "sql_engine",
  Catalog: "catalog",
  RegistryProject: "registry_project",
  Pipeline: "pipeline",
  ScheduledQuery: "scheduled_query",
  Dashboard: "dashboard",
  AiAgent: "ai_agent",
  DevWorkstation: "dev_workstation",
  CodeSession: "code_session",
  ModelServing: "model_serving",
  HfBucket: "hf_bucket",
  VolumeBackupSchedule: "volume_backup_schedule",
  GithubRunner: "github_runner",
  ForgejoRunner: "forgejo_runner",
  UserPool: "user_pool",
  FlinkDeployment: "flink_deployment",
  StreamConnector: "stream_connector",
} as const;
export type InventoryKind = (typeof InventoryKind)[keyof typeof InventoryKind];

/** Converts `InventoryKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const InventoryKindSerializer = {
  parse(json: any, path = "$"): InventoryKind {
    return decodeString(json, path) as InventoryKind;
  },

  serialize(value: InventoryKind | (string & {})): any {
    return value;
  },
};
