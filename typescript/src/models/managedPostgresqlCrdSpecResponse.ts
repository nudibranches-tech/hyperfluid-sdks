// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type EffectiveVolumeBackend,
  EffectiveVolumeBackendSerializer,
} from "./effectiveVolumeBackend.js";

export interface ManagedPostgresqlCrdSpecResponse {
  backupRetention?: string | null | undefined;
  backupSchedule?: string | null | undefined;
  cpuLimit?: string | null | undefined;
  cpuRequest?: string | null | undefined;
  effectiveVolumeBackend?: EffectiveVolumeBackend | null | undefined;
  enableSuperuserAccess: boolean;
  engine: string;
  exposeToInternet: boolean;
  hasBackup: boolean;
  /**
   * Whether the database archives somewhere: its `spec.backupTarget`, or
   * the target the platform placed it on. Without one, no backup can run.
   */
  hasBackupTarget: boolean;
  hasPooler: boolean;
  instances: number;
  memoryLimit?: string | null | undefined;
  memoryRequest?: string | null | undefined;
  /**
   * The platform chooses its backup target (`spec.backupPlacement:
   * platform`), whether or not it has placed it on one yet.
   */
  platformPlaced: boolean;
  storageClass?: string | null | undefined;
  storageSize: string;
  version: string;
}

/** Converts `ManagedPostgresqlCrdSpecResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ManagedPostgresqlCrdSpecResponseSerializer = {
  parse(json: any, path = "$"): ManagedPostgresqlCrdSpecResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "backup_retention",
        "backup_schedule",
        "cpu_limit",
        "cpu_request",
        "effective_volume_backend",
        "enable_superuser_access",
        "engine",
        "expose_to_internet",
        "has_backup",
        "has_backup_target",
        "has_pooler",
        "instances",
        "memory_limit",
        "memory_request",
        "platform_placed",
        "storage_class",
        "storage_size",
        "version",
      ]),
      backupRetention:
        json["backup_retention"] != null
          ? decodeString(json["backup_retention"], path, "backup_retention")
          : json["backup_retention"],
      backupSchedule:
        json["backup_schedule"] != null
          ? decodeString(json["backup_schedule"], path, "backup_schedule")
          : json["backup_schedule"],
      cpuLimit:
        json["cpu_limit"] != null
          ? decodeString(json["cpu_limit"], path, "cpu_limit")
          : json["cpu_limit"],
      cpuRequest:
        json["cpu_request"] != null
          ? decodeString(json["cpu_request"], path, "cpu_request")
          : json["cpu_request"],
      effectiveVolumeBackend:
        json["effective_volume_backend"] != null
          ? EffectiveVolumeBackendSerializer.parse(
              json["effective_volume_backend"],
              decodePath(path, "effective_volume_backend")
            )
          : json["effective_volume_backend"],
      enableSuperuserAccess: decodeBoolean(
        json["enable_superuser_access"],
        path,
        "enable_superuser_access"
      ),
      engine: decodeString(json["engine"], path, "engine"),
      exposeToInternet: decodeBoolean(
        json["expose_to_internet"],
        path,
        "expose_to_internet"
      ),
      hasBackup: decodeBoolean(json["has_backup"], path, "has_backup"),
      hasBackupTarget: decodeBoolean(
        json["has_backup_target"],
        path,
        "has_backup_target"
      ),
      hasPooler: decodeBoolean(json["has_pooler"], path, "has_pooler"),
      instances: decodeInteger(json["instances"], path, "instances"),
      memoryLimit:
        json["memory_limit"] != null
          ? decodeString(json["memory_limit"], path, "memory_limit")
          : json["memory_limit"],
      memoryRequest:
        json["memory_request"] != null
          ? decodeString(json["memory_request"], path, "memory_request")
          : json["memory_request"],
      platformPlaced: decodeBoolean(json["platform_placed"], path, "platform_placed"),
      storageClass:
        json["storage_class"] != null
          ? decodeString(json["storage_class"], path, "storage_class")
          : json["storage_class"],
      storageSize: decodeString(json["storage_size"], path, "storage_size"),
      version: decodeString(json["version"], path, "version"),
    };
  },

  serialize(value: ManagedPostgresqlCrdSpecResponse): any {
    return {
      ...extraProperties(value, [
        "backupRetention",
        "backupSchedule",
        "cpuLimit",
        "cpuRequest",
        "effectiveVolumeBackend",
        "enableSuperuserAccess",
        "engine",
        "exposeToInternet",
        "hasBackup",
        "hasBackupTarget",
        "hasPooler",
        "instances",
        "memoryLimit",
        "memoryRequest",
        "platformPlaced",
        "storageClass",
        "storageSize",
        "version",
      ]),
      backup_retention: value.backupRetention,
      backup_schedule: value.backupSchedule,
      cpu_limit: value.cpuLimit,
      cpu_request: value.cpuRequest,
      effective_volume_backend:
        value.effectiveVolumeBackend != null
          ? EffectiveVolumeBackendSerializer.serialize(value.effectiveVolumeBackend)
          : value.effectiveVolumeBackend,
      enable_superuser_access: value.enableSuperuserAccess,
      engine: value.engine,
      expose_to_internet: value.exposeToInternet,
      has_backup: value.hasBackup,
      has_backup_target: value.hasBackupTarget,
      has_pooler: value.hasPooler,
      instances: value.instances,
      memory_limit: value.memoryLimit,
      memory_request: value.memoryRequest,
      platform_placed: value.platformPlaced,
      storage_class: value.storageClass,
      storage_size: value.storageSize,
      version: value.version,
    };
  },
};
