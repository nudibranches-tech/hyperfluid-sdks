// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type MessageAuthorKind,
  MessageAuthorKindSerializer,
} from "./messageAuthorKind.js";
/**
 * One timeline entry.
 *
 * On the tenant plane `actor_display` has already been redacted to a generic
 * label for a platform actor, and assignment rows are absent entirely — both
 * in SQL, by `list_events_for_tenant`. Which member of the platform team
 * acted is internal routing, exactly as it is on [`SupportTicketResponse`];
 * the timeline is the one surface where that could otherwise leak, because
 * `PlatformAdminIdentity::actor()` is an email address.
 */
export interface SupportTicketEventResponse {
  actorDisplay: string;
  actorKind: MessageAuthorKind | (string & {});
  createdAt: Date;
  fromValue?: string | null | undefined;
  id: string;
  kind: string;
  toValue?: string | null | undefined;
}

/** Converts `SupportTicketEventResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const SupportTicketEventResponseSerializer = {
  parse(json: any, path = "$"): SupportTicketEventResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "actor_display",
        "actor_kind",
        "created_at",
        "from_value",
        "id",
        "kind",
        "to_value",
      ]),
      actorDisplay: decodeString(json["actor_display"], path, "actor_display"),
      actorKind: MessageAuthorKindSerializer.parse(
        json["actor_kind"],
        decodePath(path, "actor_kind")
      ),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      fromValue:
        json["from_value"] != null
          ? decodeString(json["from_value"], path, "from_value")
          : json["from_value"],
      id: decodeString(json["id"], path, "id"),
      kind: decodeString(json["kind"], path, "kind"),
      toValue:
        json["to_value"] != null
          ? decodeString(json["to_value"], path, "to_value")
          : json["to_value"],
    };
  },

  serialize(value: SupportTicketEventResponse): any {
    return {
      ...extraProperties(value, [
        "actorDisplay",
        "actorKind",
        "createdAt",
        "fromValue",
        "id",
        "kind",
        "toValue",
      ]),
      actor_display: value.actorDisplay,
      actor_kind: MessageAuthorKindSerializer.serialize(value.actorKind),
      created_at: value.createdAt,
      from_value: value.fromValue,
      id: value.id,
      kind: value.kind,
      to_value: value.toValue,
    };
  },
};
