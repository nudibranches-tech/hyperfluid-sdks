// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type PlatformUplinkAction,
  PlatformUplinkActionSerializer,
} from "./platformUplinkAction.js";
import {
  type PlatformUplinkActorKind,
  PlatformUplinkActorKindSerializer,
} from "./platformUplinkActorKind.js";
/**
 * Audit payload of the platform uplink (ADR-0071). Rows carry no
 * organization and the nil `oauth_id`: the actor is here.
 */
export interface PlatformUplinkEventLog {
  action: PlatformUplinkAction | (string & {});
  /**
   * The platform admin's validated token subject (`sub`), or the uplink's
   * ServiceAccount username as the token review reported it.
   */
  actor: string;
  /**
   * The platform admin's email when the token carries one: informational,
   * the IdP lets the user change it. Never set for an uplink or the console.
   */
  actorEmail?: string | null | undefined;
  actorKind: PlatformUplinkActorKind | (string & {});
  closeCode?: number | null | undefined;
  /** The class of an `uplink_read` or `day_sent` record. */
  dataClass?: string | null | undefined;
  dataClasses?: string[] | undefined;
  day?: string | null | undefined;
  endpointHost?: string | null | undefined;
  generation?: number | null | undefined;
  keyId?: string | null | undefined;
  lineCount?: number | null | undefined;
  organizationCount?: number | null | undefined;
  organizationScope?: string | null | undefined;
  partCount?: number | null | undefined;
  /** `UplinkFailure::as_str()`. */
  reason?: string | null | undefined;
  revision?: number | null | undefined;
  uplink: string;
  uplinkUid?: string | null | undefined;
}

/** Converts `PlatformUplinkEventLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const PlatformUplinkEventLogSerializer = {
  parse(json: any, path = "$"): PlatformUplinkEventLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "action",
        "actor",
        "actor_email",
        "actor_kind",
        "close_code",
        "data_class",
        "data_classes",
        "day",
        "endpoint_host",
        "generation",
        "key_id",
        "line_count",
        "organization_count",
        "organization_scope",
        "part_count",
        "reason",
        "revision",
        "uplink",
        "uplink_uid",
      ]),
      action: PlatformUplinkActionSerializer.parse(
        json["action"],
        decodePath(path, "action")
      ),
      actor: decodeString(json["actor"], path, "actor"),
      actorEmail:
        json["actor_email"] != null
          ? decodeString(json["actor_email"], path, "actor_email")
          : json["actor_email"],
      actorKind: PlatformUplinkActorKindSerializer.parse(
        json["actor_kind"],
        decodePath(path, "actor_kind")
      ),
      closeCode:
        json["close_code"] != null
          ? decodeInteger(json["close_code"], path, "close_code")
          : json["close_code"],
      dataClass:
        json["data_class"] != null
          ? decodeString(json["data_class"], path, "data_class")
          : json["data_class"],
      dataClasses:
        json["data_classes"] != null
          ? decodeList(
              json["data_classes"],
              path,
              "data_classes",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      day: json["day"] != null ? decodeString(json["day"], path, "day") : json["day"],
      endpointHost:
        json["endpoint_host"] != null
          ? decodeString(json["endpoint_host"], path, "endpoint_host")
          : json["endpoint_host"],
      generation:
        json["generation"] != null
          ? decodeInteger(json["generation"], path, "generation")
          : json["generation"],
      keyId:
        json["key_id"] != null
          ? decodeString(json["key_id"], path, "key_id")
          : json["key_id"],
      lineCount:
        json["line_count"] != null
          ? decodeInteger(json["line_count"], path, "line_count")
          : json["line_count"],
      organizationCount:
        json["organization_count"] != null
          ? decodeInteger(json["organization_count"], path, "organization_count")
          : json["organization_count"],
      organizationScope:
        json["organization_scope"] != null
          ? decodeString(json["organization_scope"], path, "organization_scope")
          : json["organization_scope"],
      partCount:
        json["part_count"] != null
          ? decodeInteger(json["part_count"], path, "part_count")
          : json["part_count"],
      reason:
        json["reason"] != null
          ? decodeString(json["reason"], path, "reason")
          : json["reason"],
      revision:
        json["revision"] != null
          ? decodeInteger(json["revision"], path, "revision")
          : json["revision"],
      uplink: decodeString(json["uplink"], path, "uplink"),
      uplinkUid:
        json["uplink_uid"] != null
          ? decodeString(json["uplink_uid"], path, "uplink_uid")
          : json["uplink_uid"],
    };
  },

  serialize(value: PlatformUplinkEventLog): any {
    return {
      ...extraProperties(value, [
        "action",
        "actor",
        "actorEmail",
        "actorKind",
        "closeCode",
        "dataClass",
        "dataClasses",
        "day",
        "endpointHost",
        "generation",
        "keyId",
        "lineCount",
        "organizationCount",
        "organizationScope",
        "partCount",
        "reason",
        "revision",
        "uplink",
        "uplinkUid",
      ]),
      action: PlatformUplinkActionSerializer.serialize(value.action),
      actor: value.actor,
      actor_email: value.actorEmail,
      actor_kind: PlatformUplinkActorKindSerializer.serialize(value.actorKind),
      close_code: value.closeCode,
      data_class: value.dataClass,
      data_classes: value.dataClasses,
      day: value.day,
      endpoint_host: value.endpointHost,
      generation: value.generation,
      key_id: value.keyId,
      line_count: value.lineCount,
      organization_count: value.organizationCount,
      organization_scope: value.organizationScope,
      part_count: value.partCount,
      reason: value.reason,
      revision: value.revision,
      uplink: value.uplink,
      uplink_uid: value.uplinkUid,
    };
  },
};
