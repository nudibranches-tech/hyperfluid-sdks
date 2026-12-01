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
import {
  type ComputeDockCrdPartition,
  ComputeDockCrdPartitionSerializer,
} from "./computeDockCrdPartition.js";
import {
  type EffectiveVolumeBackend,
  EffectiveVolumeBackendSerializer,
} from "./effectiveVolumeBackend.js";

export interface ComputeDockCrdSpecResponse {
  accountingEnabled: boolean;
  autoSuspendEnabled: boolean;
  autoSuspendIdleMinutes?: number | null | undefined;
  effectiveVolumeBackend?: EffectiveVolumeBackend | null | undefined;
  enabled: boolean;
  engine: string;
  homeSize: string;
  homeStorageClass?: string | null | undefined;
  loginEnabled: boolean;
  loginReplicas: number;
  partitions: ComputeDockCrdPartition[];
  restApiEnabled: boolean;
  restApiReplicas: number;
  version?: string | null | undefined;
  /** Whether the shared `/home` is backed up (`spec.volumeBackup`). */
  volumeBackupEnabled: boolean;
  /** The backup target (its name) the `/home` points go to, `null` for the platform's. */
  volumeBackupTarget?: string | null | undefined;
}

/** Converts `ComputeDockCrdSpecResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ComputeDockCrdSpecResponseSerializer = {
  parse(json: any, path = "$"): ComputeDockCrdSpecResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "accounting_enabled",
        "auto_suspend_enabled",
        "auto_suspend_idle_minutes",
        "effective_volume_backend",
        "enabled",
        "engine",
        "home_size",
        "home_storage_class",
        "login_enabled",
        "login_replicas",
        "partitions",
        "rest_api_enabled",
        "rest_api_replicas",
        "version",
        "volume_backup_enabled",
        "volume_backup_target",
      ]),
      accountingEnabled: decodeBoolean(
        json["accounting_enabled"],
        path,
        "accounting_enabled"
      ),
      autoSuspendEnabled: decodeBoolean(
        json["auto_suspend_enabled"],
        path,
        "auto_suspend_enabled"
      ),
      autoSuspendIdleMinutes:
        json["auto_suspend_idle_minutes"] != null
          ? decodeInteger(
              json["auto_suspend_idle_minutes"],
              path,
              "auto_suspend_idle_minutes"
            )
          : json["auto_suspend_idle_minutes"],
      effectiveVolumeBackend:
        json["effective_volume_backend"] != null
          ? EffectiveVolumeBackendSerializer.parse(
              json["effective_volume_backend"],
              decodePath(path, "effective_volume_backend")
            )
          : json["effective_volume_backend"],
      enabled: decodeBoolean(json["enabled"], path, "enabled"),
      engine: decodeString(json["engine"], path, "engine"),
      homeSize: decodeString(json["home_size"], path, "home_size"),
      homeStorageClass:
        json["home_storage_class"] != null
          ? decodeString(json["home_storage_class"], path, "home_storage_class")
          : json["home_storage_class"],
      loginEnabled: decodeBoolean(json["login_enabled"], path, "login_enabled"),
      loginReplicas: decodeInteger(json["login_replicas"], path, "login_replicas"),
      partitions: decodeList(
        json["partitions"],
        path,
        "partitions",
        (item: any, p: string, i: number) =>
          ComputeDockCrdPartitionSerializer.parse(item, decodePath(p, i))
      ),
      restApiEnabled: decodeBoolean(json["rest_api_enabled"], path, "rest_api_enabled"),
      restApiReplicas: decodeInteger(
        json["rest_api_replicas"],
        path,
        "rest_api_replicas"
      ),
      version:
        json["version"] != null
          ? decodeString(json["version"], path, "version")
          : json["version"],
      volumeBackupEnabled: decodeBoolean(
        json["volume_backup_enabled"],
        path,
        "volume_backup_enabled"
      ),
      volumeBackupTarget:
        json["volume_backup_target"] != null
          ? decodeString(json["volume_backup_target"], path, "volume_backup_target")
          : json["volume_backup_target"],
    };
  },

  serialize(value: ComputeDockCrdSpecResponse): any {
    return {
      ...extraProperties(value, [
        "accountingEnabled",
        "autoSuspendEnabled",
        "autoSuspendIdleMinutes",
        "effectiveVolumeBackend",
        "enabled",
        "engine",
        "homeSize",
        "homeStorageClass",
        "loginEnabled",
        "loginReplicas",
        "partitions",
        "restApiEnabled",
        "restApiReplicas",
        "version",
        "volumeBackupEnabled",
        "volumeBackupTarget",
      ]),
      accounting_enabled: value.accountingEnabled,
      auto_suspend_enabled: value.autoSuspendEnabled,
      auto_suspend_idle_minutes: value.autoSuspendIdleMinutes,
      effective_volume_backend:
        value.effectiveVolumeBackend != null
          ? EffectiveVolumeBackendSerializer.serialize(value.effectiveVolumeBackend)
          : value.effectiveVolumeBackend,
      enabled: value.enabled,
      engine: value.engine,
      home_size: value.homeSize,
      home_storage_class: value.homeStorageClass,
      login_enabled: value.loginEnabled,
      login_replicas: value.loginReplicas,
      partitions: value.partitions.map((item: any) =>
        ComputeDockCrdPartitionSerializer.serialize(item)
      ),
      rest_api_enabled: value.restApiEnabled,
      rest_api_replicas: value.restApiReplicas,
      version: value.version,
      volume_backup_enabled: value.volumeBackupEnabled,
      volume_backup_target: value.volumeBackupTarget,
    };
  },
};
