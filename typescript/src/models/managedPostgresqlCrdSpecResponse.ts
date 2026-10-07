// this file is @generated
import { extraProperties } from "../json.js";

export interface ManagedPostgresqlCrdSpecResponse {
  backupRetention?: string | null | undefined;
  backupSchedule?: string | null | undefined;
  cpuLimit?: string | null | undefined;
  cpuRequest?: string | null | undefined;
  enableSuperuserAccess: boolean;
  engine: string;
  exposeToInternet: boolean;
  hasBackup: boolean;
  hasPooler: boolean;
  instances: number;
  memoryLimit?: string | null | undefined;
  memoryRequest?: string | null | undefined;
  storageClass?: string | null | undefined;
  storageSize: string;
  version: string;
}

/** Converts `ManagedPostgresqlCrdSpecResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ManagedPostgresqlCrdSpecResponseSerializer = {
  parse(json: any): ManagedPostgresqlCrdSpecResponse {
    return {
      ...extraProperties(json, [
        "backup_retention",
        "backup_schedule",
        "cpu_limit",
        "cpu_request",
        "enable_superuser_access",
        "engine",
        "expose_to_internet",
        "has_backup",
        "has_pooler",
        "instances",
        "memory_limit",
        "memory_request",
        "storage_class",
        "storage_size",
        "version",
      ]),
      backupRetention: json["backup_retention"],
      backupSchedule: json["backup_schedule"],
      cpuLimit: json["cpu_limit"],
      cpuRequest: json["cpu_request"],
      enableSuperuserAccess: json["enable_superuser_access"],
      engine: json["engine"],
      exposeToInternet: json["expose_to_internet"],
      hasBackup: json["has_backup"],
      hasPooler: json["has_pooler"],
      instances: json["instances"],
      memoryLimit: json["memory_limit"],
      memoryRequest: json["memory_request"],
      storageClass: json["storage_class"],
      storageSize: json["storage_size"],
      version: json["version"],
    };
  },

  serialize(value: ManagedPostgresqlCrdSpecResponse): any {
    return {
      ...extraProperties(value, [
        "backupRetention",
        "backupSchedule",
        "cpuLimit",
        "cpuRequest",
        "enableSuperuserAccess",
        "engine",
        "exposeToInternet",
        "hasBackup",
        "hasPooler",
        "instances",
        "memoryLimit",
        "memoryRequest",
        "storageClass",
        "storageSize",
        "version",
      ]),
      backup_retention: value.backupRetention,
      backup_schedule: value.backupSchedule,
      cpu_limit: value.cpuLimit,
      cpu_request: value.cpuRequest,
      enable_superuser_access: value.enableSuperuserAccess,
      engine: value.engine,
      expose_to_internet: value.exposeToInternet,
      has_backup: value.hasBackup,
      has_pooler: value.hasPooler,
      instances: value.instances,
      memory_limit: value.memoryLimit,
      memory_request: value.memoryRequest,
      storage_class: value.storageClass,
      storage_size: value.storageSize,
      version: value.version,
    };
  },
};
