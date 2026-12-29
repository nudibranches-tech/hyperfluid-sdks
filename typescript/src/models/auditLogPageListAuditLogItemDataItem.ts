// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodePath, decodeString } from "../decode.js";
import { type AuditActor, AuditActorSerializer } from "./auditActor.js";
import { type AuditActorKind, AuditActorKindSerializer } from "./auditActorKind.js";
import { type AuditLogEvent, AuditLogEventSerializer } from "./auditLogEvent.js";

export interface AuditLogPageListAuditLogItemDataItem {
  actorKind: AuditActorKind | (string & {});
  createdAt: Date;
  event: AuditLogEvent;
  id: string;
  oauthId: string;
  organizationId: string;
  originalTimestamp: Date;
  /** Set only when `actor_kind` is `platform`: the client id of the platform component. */
  platformClientId?: string | null | undefined;
  /** Set only when `actor_kind` is `service_account`. */
  serviceAccountId?: string | null | undefined;
  serviceAccountName?: string | null | undefined;
  user?: AuditActor | null | undefined;
}

/** Converts `AuditLogPageListAuditLogItemDataItem` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogPageListAuditLogItemDataItemSerializer = {
  parse(json: any, path = "$"): AuditLogPageListAuditLogItemDataItem {
    decodeObject(json, path);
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
      actorKind: AuditActorKindSerializer.parse(
        json["actor_kind"],
        decodePath(path, "actor_kind")
      ),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      event: AuditLogEventSerializer.parse(json["event"], decodePath(path, "event")),
      id: decodeString(json["id"], path, "id"),
      oauthId: decodeString(json["oauth_id"], path, "oauth_id"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      originalTimestamp: decodeDateTime(
        json["original_timestamp"],
        path,
        "original_timestamp"
      ),
      platformClientId:
        json["platform_client_id"] != null
          ? decodeString(json["platform_client_id"], path, "platform_client_id")
          : json["platform_client_id"],
      serviceAccountId:
        json["service_account_id"] != null
          ? decodeString(json["service_account_id"], path, "service_account_id")
          : json["service_account_id"],
      serviceAccountName:
        json["service_account_name"] != null
          ? decodeString(json["service_account_name"], path, "service_account_name")
          : json["service_account_name"],
      user:
        json["user"] != null
          ? AuditActorSerializer.parse(json["user"], decodePath(path, "user"))
          : json["user"],
    };
  },

  serialize(value: AuditLogPageListAuditLogItemDataItem): any {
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
      user: value.user != null ? AuditActorSerializer.serialize(value.user) : value.user,
    };
  },
};
