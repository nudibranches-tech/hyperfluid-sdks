// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type EarlierRecoveryWindow,
  EarlierRecoveryWindowSerializer,
} from "./earlierRecoveryWindow.js";
import { type ResourceOrigin, ResourceOriginSerializer } from "./resourceOrigin.js";
import {
  type WorkloadPlacementView,
  WorkloadPlacementViewSerializer,
} from "./workloadPlacementView.js";

export interface ManagedPostgresqlResponse {
  /**
   * How long this database may go without shipping a WAL segment, in
   * seconds — its worst-case recovery point objective while idle.
   *
   * This is the value the running cluster is configured with, not the one
   * its spec asks for, so it bounds a point-in-time restore picker on a fact
   * rather than on an assumption. `0` means no forced segment switch, so
   * nothing bounds the lag on an idle database; `null` means the platform
   * has nothing to say — the database archives nowhere, or the operator has
   * not reported on it yet.
   */
  archiveIntervalSeconds?: number | null | undefined;
  backupPolicy: string;
  backupSchedule?: string | null | undefined;
  backupScheduleSuspend: boolean;
  backupScheduleTarget?: string | null | undefined;
  conditions?: unknown | undefined;
  configuration: string;
  createdAt: Date;
  currentPrimary?: string | null | undefined;
  databaseName: string;
  description?: string | null | undefined;
  /**
   * Archives this database wrote before it moved to another backup target,
   * each restorable to a point inside its span until `expires_at`.
   */
  earlierRecoveryWindows?: EarlierRecoveryWindow[] | undefined;
  engine: string;
  externalEndpoint?: string | null | undefined;
  /**
   * What barman says can actually be restored. All three are `null` on a
   * database that archives nowhere; `first_recoverability_point` and
   * `last_successful_backup_time` are both `null` on one that archives WAL
   * and has never had a base backup — which is not restorable, however
   * healthy its archiver looks. Right after a move to another target, the
   * last backup is the earlier archive's until the new one has its own.
   */
  firstRecoverabilityPoint?: Date | null | undefined;
  harborId: string;
  id: string;
  instances: number;
  lastFailedBackupTime?: Date | null | undefined;
  lastSuccessfulBackupTime?: Date | null | undefined;
  name: string;
  nodeTier: string;
  organizationId: string;
  phase?: string | null | undefined;
  placement?: WorkloadPlacementView | null | undefined;
  readEndpoint?: string | null | undefined;
  readyInstances: number;
  slug: string;
  source?: ResourceOrigin | null | undefined;
  storageSize: string;
  tags: string[];
  updatedAt: Date;
  version: string;
  writeEndpoint?: string | null | undefined;
}

/** Converts `ManagedPostgresqlResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ManagedPostgresqlResponseSerializer = {
  parse(json: any, path = "$"): ManagedPostgresqlResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "archive_interval_seconds",
        "backup_policy",
        "backup_schedule",
        "backup_schedule_suspend",
        "backup_schedule_target",
        "conditions",
        "configuration",
        "created_at",
        "current_primary",
        "database_name",
        "description",
        "earlier_recovery_windows",
        "engine",
        "external_endpoint",
        "first_recoverability_point",
        "harbor_id",
        "id",
        "instances",
        "last_failed_backup_time",
        "last_successful_backup_time",
        "name",
        "node_tier",
        "organization_id",
        "phase",
        "placement",
        "read_endpoint",
        "ready_instances",
        "slug",
        "source",
        "storage_size",
        "tags",
        "updated_at",
        "version",
        "write_endpoint",
      ]),
      archiveIntervalSeconds:
        json["archive_interval_seconds"] != null
          ? decodeInteger(
              json["archive_interval_seconds"],
              path,
              "archive_interval_seconds"
            )
          : json["archive_interval_seconds"],
      backupPolicy: decodeString(json["backup_policy"], path, "backup_policy"),
      backupSchedule:
        json["backup_schedule"] != null
          ? decodeString(json["backup_schedule"], path, "backup_schedule")
          : json["backup_schedule"],
      backupScheduleSuspend: decodeBoolean(
        json["backup_schedule_suspend"],
        path,
        "backup_schedule_suspend"
      ),
      backupScheduleTarget:
        json["backup_schedule_target"] != null
          ? decodeString(json["backup_schedule_target"], path, "backup_schedule_target")
          : json["backup_schedule_target"],
      conditions: json["conditions"],
      configuration: decodeString(json["configuration"], path, "configuration"),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      currentPrimary:
        json["current_primary"] != null
          ? decodeString(json["current_primary"], path, "current_primary")
          : json["current_primary"],
      databaseName: decodeString(json["database_name"], path, "database_name"),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      earlierRecoveryWindows:
        json["earlier_recovery_windows"] != null
          ? decodeList(
              json["earlier_recovery_windows"],
              path,
              "earlier_recovery_windows",
              (item: any, p: string, i: number) =>
                EarlierRecoveryWindowSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      engine: decodeString(json["engine"], path, "engine"),
      externalEndpoint:
        json["external_endpoint"] != null
          ? decodeString(json["external_endpoint"], path, "external_endpoint")
          : json["external_endpoint"],
      firstRecoverabilityPoint:
        json["first_recoverability_point"] != null
          ? decodeDateTime(
              json["first_recoverability_point"],
              path,
              "first_recoverability_point"
            )
          : json["first_recoverability_point"],
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      id: decodeString(json["id"], path, "id"),
      instances: decodeInteger(json["instances"], path, "instances"),
      lastFailedBackupTime:
        json["last_failed_backup_time"] != null
          ? decodeDateTime(
              json["last_failed_backup_time"],
              path,
              "last_failed_backup_time"
            )
          : json["last_failed_backup_time"],
      lastSuccessfulBackupTime:
        json["last_successful_backup_time"] != null
          ? decodeDateTime(
              json["last_successful_backup_time"],
              path,
              "last_successful_backup_time"
            )
          : json["last_successful_backup_time"],
      name: decodeString(json["name"], path, "name"),
      nodeTier: decodeString(json["node_tier"], path, "node_tier"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      phase:
        json["phase"] != null
          ? decodeString(json["phase"], path, "phase")
          : json["phase"],
      placement:
        json["placement"] != null
          ? WorkloadPlacementViewSerializer.parse(
              json["placement"],
              decodePath(path, "placement")
            )
          : json["placement"],
      readEndpoint:
        json["read_endpoint"] != null
          ? decodeString(json["read_endpoint"], path, "read_endpoint")
          : json["read_endpoint"],
      readyInstances: decodeInteger(json["ready_instances"], path, "ready_instances"),
      slug: decodeString(json["slug"], path, "slug"),
      source:
        json["source"] != null
          ? ResourceOriginSerializer.parse(json["source"], decodePath(path, "source"))
          : json["source"],
      storageSize: decodeString(json["storage_size"], path, "storage_size"),
      tags: decodeList(json["tags"], path, "tags", (item: any, p: string, i: number) =>
        decodeString(item, p, i)
      ),
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
      version: decodeString(json["version"], path, "version"),
      writeEndpoint:
        json["write_endpoint"] != null
          ? decodeString(json["write_endpoint"], path, "write_endpoint")
          : json["write_endpoint"],
    };
  },

  serialize(value: ManagedPostgresqlResponse): any {
    return {
      ...extraProperties(value, [
        "archiveIntervalSeconds",
        "backupPolicy",
        "backupSchedule",
        "backupScheduleSuspend",
        "backupScheduleTarget",
        "conditions",
        "configuration",
        "createdAt",
        "currentPrimary",
        "databaseName",
        "description",
        "earlierRecoveryWindows",
        "engine",
        "externalEndpoint",
        "firstRecoverabilityPoint",
        "harborId",
        "id",
        "instances",
        "lastFailedBackupTime",
        "lastSuccessfulBackupTime",
        "name",
        "nodeTier",
        "organizationId",
        "phase",
        "placement",
        "readEndpoint",
        "readyInstances",
        "slug",
        "source",
        "storageSize",
        "tags",
        "updatedAt",
        "version",
        "writeEndpoint",
      ]),
      archive_interval_seconds: value.archiveIntervalSeconds,
      backup_policy: value.backupPolicy,
      backup_schedule: value.backupSchedule,
      backup_schedule_suspend: value.backupScheduleSuspend,
      backup_schedule_target: value.backupScheduleTarget,
      conditions: value.conditions,
      configuration: value.configuration,
      created_at: value.createdAt,
      current_primary: value.currentPrimary,
      database_name: value.databaseName,
      description: value.description,
      earlier_recovery_windows:
        value.earlierRecoveryWindows != null
          ? value.earlierRecoveryWindows.map((item: any) =>
              EarlierRecoveryWindowSerializer.serialize(item)
            )
          : undefined,
      engine: value.engine,
      external_endpoint: value.externalEndpoint,
      first_recoverability_point: value.firstRecoverabilityPoint,
      harbor_id: value.harborId,
      id: value.id,
      instances: value.instances,
      last_failed_backup_time: value.lastFailedBackupTime,
      last_successful_backup_time: value.lastSuccessfulBackupTime,
      name: value.name,
      node_tier: value.nodeTier,
      organization_id: value.organizationId,
      phase: value.phase,
      placement:
        value.placement != null
          ? WorkloadPlacementViewSerializer.serialize(value.placement)
          : value.placement,
      read_endpoint: value.readEndpoint,
      ready_instances: value.readyInstances,
      slug: value.slug,
      source:
        value.source != null
          ? ResourceOriginSerializer.serialize(value.source)
          : value.source,
      storage_size: value.storageSize,
      tags: value.tags,
      updated_at: value.updatedAt,
      version: value.version,
      write_endpoint: value.writeEndpoint,
    };
  },
};
