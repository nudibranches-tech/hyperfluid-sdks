// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
import { type AuditActorKind, AuditActorKindSerializer } from "./auditActorKind.js";
import { type AuditLogEvent, AuditLogEventSerializer } from "./auditLogEvent.js";
import { type User, UserSerializer } from "./user.js";

export interface PaginatedResponseListAuditLogItemDataItem {
  actorKind: AuditActorKind;
  createdAt: Date;
  event: AuditLogEvent;
  id: string;
  oauthId: string;
  organizationId: string;
  originalTimestamp: Date;
  /** Set only when `actor_kind` is `platform` — see `AuditEntry::platform_client_id`. */
  platformClientId?: string | null | undefined;
  /** Set only when `actor_kind` is `service_account`. */
  serviceAccountId?: string | null | undefined;
  serviceAccountName?: string | null | undefined;
  user?: User | null | undefined;
}

/** Converts `PaginatedResponseListAuditLogItemDataItem` values from (`parse`) and to (`serialize`) their JSON form. */
export const PaginatedResponseListAuditLogItemDataItemSerializer = {
  parse(json: any): PaginatedResponseListAuditLogItemDataItem {
    return {
      ...extraProperties(json, [
        "actor_kind",
        "created_at",
        "event",
        "id",
        "oauth_id",
        "organization_id",
        "original_timestamp",
        "platform_client_id",
        "service_account_id",
        "service_account_name",
        "user",
      ]),
      actorKind: AuditActorKindSerializer.parse(json["actor_kind"]),
      createdAt: parseDateTime(json["created_at"]),
      event: AuditLogEventSerializer.parse(json["event"]),
      id: json["id"],
      oauthId: json["oauth_id"],
      organizationId: json["organization_id"],
      originalTimestamp: parseDateTime(json["original_timestamp"]),
      platformClientId: json["platform_client_id"],
      serviceAccountId: json["service_account_id"],
      serviceAccountName: json["service_account_name"],
      user: json["user"] != null ? UserSerializer.parse(json["user"]) : json["user"],
    };
  },

  serialize(value: PaginatedResponseListAuditLogItemDataItem): any {
    return {
      ...extraProperties(value, [
        "actorKind",
        "createdAt",
        "event",
        "id",
        "oauthId",
        "organizationId",
        "originalTimestamp",
        "platformClientId",
        "serviceAccountId",
        "serviceAccountName",
        "user",
      ]),
      actor_kind: AuditActorKindSerializer.serialize(value.actorKind),
      created_at: value.createdAt,
      event: AuditLogEventSerializer.serialize(value.event),
      id: value.id,
      oauth_id: value.oauthId,
      organization_id: value.organizationId,
      original_timestamp: value.originalTimestamp,
      platform_client_id: value.platformClientId,
      service_account_id: value.serviceAccountId,
      service_account_name: value.serviceAccountName,
      user: value.user != null ? UserSerializer.serialize(value.user) : value.user,
    };
  },
};
