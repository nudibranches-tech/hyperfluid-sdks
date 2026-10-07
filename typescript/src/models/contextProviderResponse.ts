// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
/** Response for a context provider. */
export interface ContextProviderResponse {
  createdAt: Date;
  enabled: boolean;
  id: string;
  lastSyncAt?: Date | null | undefined;
  lastSyncError?: string | null | undefined;
  lastSyncStatus?: string | null | undefined;
  lastSyncUserCount?: number | null | undefined;
  name: string;
  organizationId: string;
  providerType: string;
  syncIntervalSeconds: number;
  updatedAt: Date;
}

/** Converts `ContextProviderResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ContextProviderResponseSerializer = {
  parse(json: any): ContextProviderResponse {
    return {
      ...extraProperties(json, [
        "created_at",
        "enabled",
        "id",
        "last_sync_at",
        "last_sync_error",
        "last_sync_status",
        "last_sync_user_count",
        "name",
        "organization_id",
        "provider_type",
        "sync_interval_seconds",
        "updated_at",
      ]),
      createdAt: parseDateTime(json["created_at"]),
      enabled: json["enabled"],
      id: json["id"],
      lastSyncAt:
        json["last_sync_at"] != null
          ? parseDateTime(json["last_sync_at"])
          : json["last_sync_at"],
      lastSyncError: json["last_sync_error"],
      lastSyncStatus: json["last_sync_status"],
      lastSyncUserCount: json["last_sync_user_count"],
      name: json["name"],
      organizationId: json["organization_id"],
      providerType: json["provider_type"],
      syncIntervalSeconds: json["sync_interval_seconds"],
      updatedAt: parseDateTime(json["updated_at"]),
    };
  },

  serialize(value: ContextProviderResponse): any {
    return {
      ...extraProperties(value, [
        "createdAt",
        "enabled",
        "id",
        "lastSyncAt",
        "lastSyncError",
        "lastSyncStatus",
        "lastSyncUserCount",
        "name",
        "organizationId",
        "providerType",
        "syncIntervalSeconds",
        "updatedAt",
      ]),
      created_at: value.createdAt,
      enabled: value.enabled,
      id: value.id,
      last_sync_at: value.lastSyncAt,
      last_sync_error: value.lastSyncError,
      last_sync_status: value.lastSyncStatus,
      last_sync_user_count: value.lastSyncUserCount,
      name: value.name,
      organization_id: value.organizationId,
      provider_type: value.providerType,
      sync_interval_seconds: value.syncIntervalSeconds,
      updated_at: value.updatedAt,
    };
  },
};
