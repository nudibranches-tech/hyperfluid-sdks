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
import { type WorkloadEgress, WorkloadEgressSerializer } from "./workloadEgress.js";
import {
  type WorkloadEgressStatus,
  WorkloadEgressStatusSerializer,
} from "./workloadEgressStatus.js";

export interface ManagedPostgresqlCrdSpecResponse {
  backupRetention?: string | null | undefined;
  backupSchedule?: string | null | undefined;
  cpuLimit?: string | null | undefined;
  cpuRequest?: string | null | undefined;
  effectiveVolumeBackend?: EffectiveVolumeBackend | null | undefined;
  egress?: WorkloadEgress | null | undefined;
  egressStatus?: WorkloadEgressStatus | null | undefined;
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
   * The placement group the owner chose, `spec.placementGroup`.
   * Absent: the database takes the defaults (where it runs is in the
   * instance's `placement`).
   */
  placementGroup?: string | null | undefined;
  /**
   * The platform chooses its backup target (`spec.backupPlacement:
   * platform`), whether or not it has placed it on one yet.
   */
  platformPlaced: boolean;
  /**
   * `spec.portForward` is on, so principals holding
   * `managed_postgresql:port_forward` on this database may open
   * `hfctl port-forward` tunnels to its PostgreSQL port. `false` when the
   * owner never set it. Absent (an older console) reads as off.
   */
  portForward?: boolean | undefined;
  /**
   * Whether the effective `managed_postgresql_port_forward` security rule
   * lets the flag take effect for this organization (it folds in the
   * platform-wide `port_forward` rule and the availability). Off means
   * port forwarding is disabled by the platform administrator, whatever
   * `port_forward` says. Read-only, never accepted as input. An older
   * console does not send it.
   */
  portForwardAllowed?: boolean | undefined;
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
        "egress",
        "egress_status",
        "enable_superuser_access",
        "engine",
        "expose_to_internet",
        "has_backup",
        "has_backup_target",
        "has_pooler",
        "instances",
        "memory_limit",
        "memory_request",
        "placement_group",
        "platform_placed",
        "port_forward",
        "port_forward_allowed",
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
      egress:
        json["egress"] != null
          ? WorkloadEgressSerializer.parse(json["egress"], decodePath(path, "egress"))
          : json["egress"],
      egressStatus:
        json["egress_status"] != null
          ? WorkloadEgressStatusSerializer.parse(
              json["egress_status"],
              decodePath(path, "egress_status")
            )
          : json["egress_status"],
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
      placementGroup:
        json["placement_group"] != null
          ? decodeString(json["placement_group"], path, "placement_group")
          : json["placement_group"],
      platformPlaced: decodeBoolean(json["platform_placed"], path, "platform_placed"),
      portForward:
        json["port_forward"] != null
          ? decodeBoolean(json["port_forward"], path, "port_forward")
          : undefined,
      portForwardAllowed:
        json["port_forward_allowed"] != null
          ? decodeBoolean(json["port_forward_allowed"], path, "port_forward_allowed")
          : undefined,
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
        "egress",
        "egressStatus",
        "enableSuperuserAccess",
        "engine",
        "exposeToInternet",
        "hasBackup",
        "hasBackupTarget",
        "hasPooler",
        "instances",
        "memoryLimit",
        "memoryRequest",
        "placementGroup",
        "platformPlaced",
        "portForward",
        "portForwardAllowed",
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
      egress:
        value.egress != null
          ? WorkloadEgressSerializer.serialize(value.egress)
          : value.egress,
      egress_status:
        value.egressStatus != null
          ? WorkloadEgressStatusSerializer.serialize(value.egressStatus)
          : value.egressStatus,
      enable_superuser_access: value.enableSuperuserAccess,
      engine: value.engine,
      expose_to_internet: value.exposeToInternet,
      has_backup: value.hasBackup,
      has_backup_target: value.hasBackupTarget,
      has_pooler: value.hasPooler,
      instances: value.instances,
      memory_limit: value.memoryLimit,
      memory_request: value.memoryRequest,
      placement_group: value.placementGroup,
      platform_placed: value.platformPlaced,
      port_forward: value.portForward,
      port_forward_allowed: value.portForwardAllowed,
      storage_class: value.storageClass,
      storage_size: value.storageSize,
      version: value.version,
    };
  },
};
