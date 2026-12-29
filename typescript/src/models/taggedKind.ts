// this file is @generated
import { decodeString } from "../decode.js";
/**
 * A kind of resource that carries tags. `HFBucket` (S3 key/value tags in its
 * spec) and app templates (catalog categories) are deliberately not here.
 */
export const TaggedKind = {
  ContainerApp: "container_app",
  ManagedPostgresql: "managed_postgresql",
  KvCache: "kv_cache",
  Rabbitmq: "rabbitmq",
  VirtualMachine: "virtual_machine",
  Airflow: "airflow",
  Nextflow: "nextflow",
  AppInstance: "app_instance",
  ComputeDock: "compute_dock",
  BackupTarget: "backup_target",
  SavedQuery: "saved_query",
  Secret: "secret",
  ManagedPostgresqlUser: "managed_postgresql_user",
  VirtualMachineUser: "virtual_machine_user",
} as const;
export type TaggedKind = (typeof TaggedKind)[keyof typeof TaggedKind];

/** Converts `TaggedKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const TaggedKindSerializer = {
  parse(json: any, path = "$"): TaggedKind {
    return decodeString(json, path) as TaggedKind;
  },

  serialize(value: TaggedKind | (string & {})): any {
    return value;
  },
};
