// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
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
  actorKind: MessageAuthorKind;
  createdAt: Date;
  fromValue?: string | null | undefined;
  id: string;
  kind: string;
  toValue?: string | null | undefined;
}

/** Converts `SupportTicketEventResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const SupportTicketEventResponseSerializer = {
  parse(json: any): SupportTicketEventResponse {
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
      actorDisplay: json["actor_display"],
      actorKind: MessageAuthorKindSerializer.parse(json["actor_kind"]),
      createdAt: parseDateTime(json["created_at"]),
      fromValue: json["from_value"],
      id: json["id"],
      kind: json["kind"],
      toValue: json["to_value"],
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
