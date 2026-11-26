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
import { type AutoSuspendInput, AutoSuspendInputSerializer } from "./autoSuspendInput.js";
import {
  type ComputeEngineInput,
  ComputeEngineInputSerializer,
} from "./computeEngineInput.js";
import { type PartitionInput, PartitionInputSerializer } from "./partitionInput.js";
import {
  type VolumeBackupInput,
  VolumeBackupInputSerializer,
} from "./volumeBackupInput.js";

export interface CreateComputeDockCrdRequestBody {
  /**
   * Whether to run `slurmdbd` accounting (`sacct` history). Off by default,
   * and only honoured on a cluster whose operator is configured with an
   * accounting database (ADR-0040).
   */
  accountingEnabled?: boolean | undefined;
  autoSuspend?: AutoSuspendInput | null | undefined;
  /** Optional description (DB-only, not stored in the CRD). */
  description?: string | null | undefined;
  /** When false, the operator suspends the cluster. Defaults to true. */
  enabled?: boolean | undefined;
  engine?: ComputeEngineInput | undefined;
  /** Shared `/home` volume size (K8s `Quantity`, e.g. `"20Gi"`). */
  homeSize?: string | undefined;
  /**
   * RWX StorageClass for `/home`. Falls back to the operator default.
   * Under the `Enforced` volume catalogue the class must belong to a
   * backend granted to the environment (else 422); prefer `volume_backend`.
   * Mutually exclusive with `volume_backend`.
   */
  homeStorageClass?: string | null | undefined;
  /** Whether to run an SSH login node. Defaults to true. */
  loginEnabled?: boolean | undefined;
  /** Number of load-balanced login replicas. */
  loginReplicas?: number | undefined;
  /**
   * Must be a valid slug: lowercase letters, digits, and hyphens only; cannot
   * start or end with a hyphen.
   */
  name: string;
  /**
   * Let jobs run inside their own OCI image via Pyxis/enroot
   * (`srun --container-image=...`). Off by default (ADR-0041).
   */
  ociJobs?: boolean | undefined;
  /** Compute partitions. At least one is required. */
  partitions: PartitionInput[];
  /** Whether to run `slurmrestd` (REST submission). Defaults to true. */
  restApiEnabled?: boolean | undefined;
  /** Number of `slurmrestd` replicas. */
  restApiReplicas?: number | undefined;
  /** User-defined tags (DB-only, not stored in the CRD). */
  tags?: string[] | undefined;
  /**
   * Slinky image tag shared by all Slurm components. When omitted the
   * operator uses its configured default.
   */
  version?: string | null | undefined;
  /**
   * Volume backend (a `VolumeBackend` id, from
   * `GET /organizations/{id}/volume-backends?product=ComputeDockHome`) for
   * `/home`, which needs `ReadWriteMany`. Absent, the platform resolves
   * the default when the dock is reconciled and nothing is stored. Mutually
   * exclusive with `home_storage_class`; `403` when the backend is not
   * granted to the environment, `422` when it is not ready or is not
   * `ReadWriteMany`.
   */
  volumeBackend?: string | null | undefined;
  volumeBackup?: VolumeBackupInput | null | undefined;
}

/** Converts `CreateComputeDockCrdRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateComputeDockCrdRequestBodySerializer = {
  parse(json: any, path = "$"): CreateComputeDockCrdRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "accounting_enabled",
        "auto_suspend",
        "description",
        "enabled",
        "engine",
        "home_size",
        "home_storage_class",
        "login_enabled",
        "login_replicas",
        "name",
        "oci_jobs",
        "partitions",
        "rest_api_enabled",
        "rest_api_replicas",
        "tags",
        "version",
        "volume_backend",
        "volume_backup",
      ]),
      accountingEnabled:
        json["accounting_enabled"] != null
          ? decodeBoolean(json["accounting_enabled"], path, "accounting_enabled")
          : undefined,
      autoSuspend:
        json["auto_suspend"] != null
          ? AutoSuspendInputSerializer.parse(
              json["auto_suspend"],
              decodePath(path, "auto_suspend")
            )
          : json["auto_suspend"],
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      enabled:
        json["enabled"] != null
          ? decodeBoolean(json["enabled"], path, "enabled")
          : undefined,
      engine:
        json["engine"] != null
          ? ComputeEngineInputSerializer.parse(json["engine"], decodePath(path, "engine"))
          : undefined,
      homeSize:
        json["home_size"] != null
          ? decodeString(json["home_size"], path, "home_size")
          : undefined,
      homeStorageClass:
        json["home_storage_class"] != null
          ? decodeString(json["home_storage_class"], path, "home_storage_class")
          : json["home_storage_class"],
      loginEnabled:
        json["login_enabled"] != null
          ? decodeBoolean(json["login_enabled"], path, "login_enabled")
          : undefined,
      loginReplicas:
        json["login_replicas"] != null
          ? decodeInteger(json["login_replicas"], path, "login_replicas")
          : undefined,
      name: decodeString(json["name"], path, "name"),
      ociJobs:
        json["oci_jobs"] != null
          ? decodeBoolean(json["oci_jobs"], path, "oci_jobs")
          : undefined,
      partitions: decodeList(
        json["partitions"],
        path,
        "partitions",
        (item: any, p: string, i: number) =>
          PartitionInputSerializer.parse(item, decodePath(p, i))
      ),
      restApiEnabled:
        json["rest_api_enabled"] != null
          ? decodeBoolean(json["rest_api_enabled"], path, "rest_api_enabled")
          : undefined,
      restApiReplicas:
        json["rest_api_replicas"] != null
          ? decodeInteger(json["rest_api_replicas"], path, "rest_api_replicas")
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
          : json["version"],
      volumeBackend:
        json["volume_backend"] != null
          ? decodeString(json["volume_backend"], path, "volume_backend")
          : json["volume_backend"],
      volumeBackup:
        json["volume_backup"] != null
          ? VolumeBackupInputSerializer.parse(
              json["volume_backup"],
              decodePath(path, "volume_backup")
            )
          : json["volume_backup"],
    };
  },

  serialize(value: CreateComputeDockCrdRequestBody): any {
    return {
      ...extraProperties(value, [
        "accountingEnabled",
        "autoSuspend",
        "description",
        "enabled",
        "engine",
        "homeSize",
        "homeStorageClass",
        "loginEnabled",
        "loginReplicas",
        "name",
        "ociJobs",
        "partitions",
        "restApiEnabled",
        "restApiReplicas",
        "tags",
        "version",
        "volumeBackend",
        "volumeBackup",
      ]),
      accounting_enabled: value.accountingEnabled,
      auto_suspend:
        value.autoSuspend != null
          ? AutoSuspendInputSerializer.serialize(value.autoSuspend)
          : value.autoSuspend,
      description: value.description,
      enabled: value.enabled,
      engine:
        value.engine != null
          ? ComputeEngineInputSerializer.serialize(value.engine)
          : undefined,
      home_size: value.homeSize,
      home_storage_class: value.homeStorageClass,
      login_enabled: value.loginEnabled,
      login_replicas: value.loginReplicas,
      name: value.name,
      oci_jobs: value.ociJobs,
      partitions: value.partitions.map((item: any) =>
        PartitionInputSerializer.serialize(item)
      ),
      rest_api_enabled: value.restApiEnabled,
      rest_api_replicas: value.restApiReplicas,
      tags: value.tags,
      version: value.version,
      volume_backend: value.volumeBackend,
      volume_backup:
        value.volumeBackup != null
          ? VolumeBackupInputSerializer.serialize(value.volumeBackup)
          : value.volumeBackup,
    };
  },
};
