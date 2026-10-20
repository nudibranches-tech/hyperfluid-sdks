// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeInteger,
  decodeObject,
  decodeString,
} from "../decode.js";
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
  parse(json: any, path = "$"): ContextProviderResponse {
    decodeObject(json, path);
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
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      enabled: decodeBoolean(json["enabled"], path, "enabled"),
      id: decodeString(json["id"], path, "id"),
      lastSyncAt:
        json["last_sync_at"] != null
          ? decodeDateTime(json["last_sync_at"], path, "last_sync_at")
          : json["last_sync_at"],
      lastSyncError:
        json["last_sync_error"] != null
          ? decodeString(json["last_sync_error"], path, "last_sync_error")
          : json["last_sync_error"],
      lastSyncStatus:
        json["last_sync_status"] != null
          ? decodeString(json["last_sync_status"], path, "last_sync_status")
          : json["last_sync_status"],
      lastSyncUserCount:
        json["last_sync_user_count"] != null
          ? decodeInteger(json["last_sync_user_count"], path, "last_sync_user_count")
          : json["last_sync_user_count"],
      name: decodeString(json["name"], path, "name"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      providerType: decodeString(json["provider_type"], path, "provider_type"),
      syncIntervalSeconds: decodeInteger(
        json["sync_interval_seconds"],
        path,
        "sync_interval_seconds"
      ),
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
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
