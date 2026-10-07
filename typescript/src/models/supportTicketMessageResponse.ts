// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
import {
  type MessageAuthorKind,
  MessageAuthorKindSerializer,
} from "./messageAuthorKind.js";
/**
 * One message in a thread.
 *
 * There is no `internal_note` field, and that is deliberate: the tenant read
 * filters internal notes out in SQL, so a flag here could only ever be
 * `false` — and publishing it would invite a future caller to trust it
 * instead of the query.
 */
export interface SupportTicketMessageResponse {
  authorDisplay: string;
  authorKind: MessageAuthorKind;
  bodyMarkdown: string;
  createdAt: Date;
  id: string;
  ticketId: string;
}

/** Converts `SupportTicketMessageResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const SupportTicketMessageResponseSerializer = {
  parse(json: any): SupportTicketMessageResponse {
    return {
      ...extraProperties(json, [
        "author_display",
        "author_kind",
        "body_markdown",
        "created_at",
        "id",
        "ticket_id",
      ]),
      authorDisplay: json["author_display"],
      authorKind: MessageAuthorKindSerializer.parse(json["author_kind"]),
      bodyMarkdown: json["body_markdown"],
      createdAt: parseDateTime(json["created_at"]),
      id: json["id"],
      ticketId: json["ticket_id"],
    };
  },

  serialize(value: SupportTicketMessageResponse): any {
    return {
      ...extraProperties(value, [
        "authorDisplay",
        "authorKind",
        "bodyMarkdown",
        "createdAt",
        "id",
        "ticketId",
      ]),
      author_display: value.authorDisplay,
      author_kind: MessageAuthorKindSerializer.serialize(value.authorKind),
      body_markdown: value.bodyMarkdown,
      created_at: value.createdAt,
      id: value.id,
      ticket_id: value.ticketId,
    };
  },
};
