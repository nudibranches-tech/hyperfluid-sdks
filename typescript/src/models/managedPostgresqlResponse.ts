// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
import { type ResourceOrigin, ResourceOriginSerializer } from "./resourceOrigin.js";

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
  engine: string;
  externalEndpoint?: string | null | undefined;
  /**
   * What barman says can actually be restored. All three are `null` on a
   * database that archives nowhere; `first_recoverability_point` and
   * `last_successful_backup_time` are both `null` on one that archives WAL
   * and has never had a base backup — which is not restorable, however
   * healthy its archiver looks.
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
  parse(json: any): ManagedPostgresqlResponse {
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
      archiveIntervalSeconds: json["archive_interval_seconds"],
      backupPolicy: json["backup_policy"],
      backupSchedule: json["backup_schedule"],
      backupScheduleSuspend: json["backup_schedule_suspend"],
      backupScheduleTarget: json["backup_schedule_target"],
      conditions: json["conditions"],
      configuration: json["configuration"],
      createdAt: parseDateTime(json["created_at"]),
      currentPrimary: json["current_primary"],
      databaseName: json["database_name"],
      description: json["description"],
      engine: json["engine"],
      externalEndpoint: json["external_endpoint"],
      firstRecoverabilityPoint:
        json["first_recoverability_point"] != null
          ? parseDateTime(json["first_recoverability_point"])
          : json["first_recoverability_point"],
      harborId: json["harbor_id"],
      id: json["id"],
      instances: json["instances"],
      lastFailedBackupTime:
        json["last_failed_backup_time"] != null
          ? parseDateTime(json["last_failed_backup_time"])
          : json["last_failed_backup_time"],
      lastSuccessfulBackupTime:
        json["last_successful_backup_time"] != null
          ? parseDateTime(json["last_successful_backup_time"])
          : json["last_successful_backup_time"],
      name: json["name"],
      nodeTier: json["node_tier"],
      organizationId: json["organization_id"],
      phase: json["phase"],
      readEndpoint: json["read_endpoint"],
      readyInstances: json["ready_instances"],
      slug: json["slug"],
      source:
        json["source"] != null
          ? ResourceOriginSerializer.parse(json["source"])
          : json["source"],
      storageSize: json["storage_size"],
      tags: json["tags"],
      updatedAt: parseDateTime(json["updated_at"]),
      version: json["version"],
      writeEndpoint: json["write_endpoint"],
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
