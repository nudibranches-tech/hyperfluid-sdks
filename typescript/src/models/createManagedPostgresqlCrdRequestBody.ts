// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type BackupPlacement, BackupPlacementSerializer } from "./backupPlacement.js";
import { type BackupPolicy, BackupPolicySerializer } from "./backupPolicy.js";
import { type Configuration, ConfigurationSerializer } from "./configuration.js";
import { type Engine, EngineSerializer } from "./engine.js";
import { type NodeTier, NodeTierSerializer } from "./nodeTier.js";
import { type PitrRequest, PitrRequestSerializer } from "./pitrRequest.js";
import {
  type RestoreFromBackup,
  RestoreFromBackupSerializer,
} from "./restoreFromBackup.js";

export interface CreateManagedPostgresqlCrdRequestBody {
  backupPlacement?: BackupPlacement | null | undefined;
  backupPolicy?: BackupPolicy | null | undefined;
  /**
   * BackupTarget to use for on-demand and scheduled backups. Required when
   * `backup_policy` is `automated`. Optional for `manual`, where it enables
   * on-demand backups (target only, no schedule).
   */
  backupTargetId?: string | null | undefined;
  configuration?: Configuration | undefined;
  /**
   * Name of the application database to create inside the PostgreSQL cluster.
   * Must be a valid PostgreSQL identifier: lowercase letters, digits, and underscores only; must start with a letter or underscore.
   */
  databaseName: string;
  /** Optional description for this database instance */
  description?: string | null | undefined;
  engine?: Engine | null | undefined;
  /**
   * When true, the operator creates an external NodePort Service and publishes
   * the endpoint. Defaults to false — clusters are private (in-cluster only)
   * unless explicitly opted in.
   */
  exposeToInternet?: boolean | undefined;
  /**
   * Extensions to enable from the platform catalog, by name. Each must be
   * offered for the database's `engine`, which follows them when absent
   * (PostGIS extensions need the `postgis` engine). Absent or empty enables none.
   */
  extensions?: string[] | undefined;
  /** Must be a valid slug: lowercase letters, digits, and hyphens only; cannot start or end with a hyphen. */
  name: string;
  nodeTier?: NodeTier | undefined;
  pitr?: PitrRequest | null | undefined;
  restore?: RestoreFromBackup | null | undefined;
  /** Storage capacity in GB (1-30) */
  storageCapacity?: number | undefined;
  /** User-defined tags */
  tags?: string[] | undefined;
  /** PostgreSQL major version, 14 or newer (e.g. "17"); PostgreSQL 13 is end of life. */
  version?: string | undefined;
  /**
   * Volume backend (a `VolumeBackend` id, from
   * `GET /organizations/{id}/volume-backends?product=ManagedPostgreSQL`)
   * to place the database volume on, WAL included. Absent, the platform
   * resolves the default (environment, organization, then platform) when
   * the database is reconciled, and nothing is stored in the resource; a
   * restore does not inherit the source's backend. `403` when the backend
   * is not granted to the environment, `422` when it is not ready.
   */
  volumeBackend?: string | null | undefined;
}

/** Converts `CreateManagedPostgresqlCrdRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateManagedPostgresqlCrdRequestBodySerializer = {
  parse(json: any, path = "$"): CreateManagedPostgresqlCrdRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "backup_placement",
        "backup_policy",
        "backup_target_id",
        "configuration",
        "database_name",
        "description",
        "engine",
        "expose_to_internet",
        "extensions",
        "name",
        "node_tier",
        "pitr",
        "restore",
        "storage_capacity",
        "tags",
        "version",
        "volume_backend",
      ]),
      backupPlacement:
        json["backup_placement"] != null
          ? BackupPlacementSerializer.parse(
              json["backup_placement"],
              decodePath(path, "backup_placement")
            )
          : json["backup_placement"],
      backupPolicy:
        json["backup_policy"] != null
          ? BackupPolicySerializer.parse(
              json["backup_policy"],
              decodePath(path, "backup_policy")
            )
          : json["backup_policy"],
      backupTargetId:
        json["backup_target_id"] != null
          ? decodeString(json["backup_target_id"], path, "backup_target_id")
          : json["backup_target_id"],
      configuration:
        json["configuration"] != null
          ? ConfigurationSerializer.parse(
              json["configuration"],
              decodePath(path, "configuration")
            )
          : undefined,
      databaseName: decodeString(json["database_name"], path, "database_name"),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      engine:
        json["engine"] != null
          ? EngineSerializer.parse(json["engine"], decodePath(path, "engine"))
          : json["engine"],
      exposeToInternet:
        json["expose_to_internet"] != null
          ? decodeBoolean(json["expose_to_internet"], path, "expose_to_internet")
          : undefined,
      extensions:
        json["extensions"] != null
          ? decodeList(
              json["extensions"],
              path,
              "extensions",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      name: decodeString(json["name"], path, "name"),
      nodeTier:
        json["node_tier"] != null
          ? NodeTierSerializer.parse(json["node_tier"], decodePath(path, "node_tier"))
          : undefined,
      pitr:
        json["pitr"] != null
          ? PitrRequestSerializer.parse(json["pitr"], decodePath(path, "pitr"))
          : json["pitr"],
      restore:
        json["restore"] != null
          ? RestoreFromBackupSerializer.parse(
              json["restore"],
              decodePath(path, "restore")
            )
          : json["restore"],
      storageCapacity:
        json["storage_capacity"] != null
          ? decodeInteger(json["storage_capacity"], path, "storage_capacity")
          : undefined,
      tags:
        json["tags"] != null
          ? decodeList(json["tags"], path, "tags", (item: any, p: string, i: number) =>
              decodeString(item, p, i)
            )
          : undefined,
      version:
        json["version"] != null
          ? decodeString(json["version"], path, "version")
          : undefined,
      volumeBackend:
        json["volume_backend"] != null
          ? decodeString(json["volume_backend"], path, "volume_backend")
          : json["volume_backend"],
    };
  },

  serialize(value: CreateManagedPostgresqlCrdRequestBody): any {
    return {
      ...extraProperties(value, [
        "backupPlacement",
        "backupPolicy",
        "backupTargetId",
        "configuration",
        "databaseName",
        "description",
        "engine",
        "exposeToInternet",
        "extensions",
        "name",
        "nodeTier",
        "pitr",
        "restore",
        "storageCapacity",
        "tags",
        "version",
        "volumeBackend",
      ]),
      backup_placement:
        value.backupPlacement != null
          ? BackupPlacementSerializer.serialize(value.backupPlacement)
          : value.backupPlacement,
      backup_policy:
        value.backupPolicy != null
          ? BackupPolicySerializer.serialize(value.backupPolicy)
          : value.backupPolicy,
      backup_target_id: value.backupTargetId,
      configuration:
        value.configuration != null
          ? ConfigurationSerializer.serialize(value.configuration)
          : undefined,
      database_name: value.databaseName,
      description: value.description,
      engine:
        value.engine != null ? EngineSerializer.serialize(value.engine) : value.engine,
      expose_to_internet: value.exposeToInternet,
      extensions: value.extensions,
      name: value.name,
      node_tier:
        value.nodeTier != null ? NodeTierSerializer.serialize(value.nodeTier) : undefined,
      pitr: value.pitr != null ? PitrRequestSerializer.serialize(value.pitr) : value.pitr,
      restore:
        value.restore != null
          ? RestoreFromBackupSerializer.serialize(value.restore)
          : value.restore,
      storage_capacity: value.storageCapacity,
      tags: value.tags,
      version: value.version,
      volume_backend: value.volumeBackend,
    };
  },
};
