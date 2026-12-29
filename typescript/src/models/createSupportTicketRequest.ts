// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type TicketCategory, TicketCategorySerializer } from "./ticketCategory.js";
import { type TicketPriority, TicketPrioritySerializer } from "./ticketPriority.js";
/**
 * Opening a ticket. No `status` and no assignee by construction — both are
 * decided by the conversation and by the platform team, never by the form.
 */
export interface CreateSupportTicketRequest {
  bodyMarkdown: string;
  category?: TicketCategory | null | undefined;
  /**
   * Context carried from the page the reporter was on. Everything here is
   * shown to them on the form before the ticket is sent — the console
   * collects nothing the customer has not seen.
   */
  harborId?: string | null | undefined;
  hyperfluidVersion?: string | null | undefined;
  /** Locale of the reporter's browser, as a language tag (`fr-FR`). */
  locale?: string | null | undefined;
  priority?: TicketPriority | null | undefined;
  resourceId?: string | null | undefined;
  resourceKind?: string | null | undefined;
  /** Path of the console page the reporter came from. */
  route?: string | null | undefined;
  subject: string;
}

/** Converts `CreateSupportTicketRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateSupportTicketRequestSerializer = {
  parse(json: any, path = "$"): CreateSupportTicketRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "body_markdown",
        "category",
        "harbor_id",
        "hyperfluid_version",
        "locale",
        "priority",
        "resource_id",
        "resource_kind",
        "route",
        "subject",
      ]),
      bodyMarkdown: decodeString(json["body_markdown"], path, "body_markdown"),
      category:
        json["category"] != null
          ? TicketCategorySerializer.parse(json["category"], decodePath(path, "category"))
          : json["category"],
      harborId:
        json["harbor_id"] != null
          ? decodeString(json["harbor_id"], path, "harbor_id")
          : json["harbor_id"],
      hyperfluidVersion:
        json["hyperfluid_version"] != null
          ? decodeString(json["hyperfluid_version"], path, "hyperfluid_version")
          : json["hyperfluid_version"],
      locale:
        json["locale"] != null
          ? decodeString(json["locale"], path, "locale")
          : json["locale"],
      priority:
        json["priority"] != null
          ? TicketPrioritySerializer.parse(json["priority"], decodePath(path, "priority"))
          : json["priority"],
      resourceId:
        json["resource_id"] != null
          ? decodeString(json["resource_id"], path, "resource_id")
          : json["resource_id"],
      resourceKind:
        json["resource_kind"] != null
          ? decodeString(json["resource_kind"], path, "resource_kind")
          : json["resource_kind"],
      route:
        json["route"] != null
          ? decodeString(json["route"], path, "route")
          : json["route"],
      subject: decodeString(json["subject"], path, "subject"),
    };
  },

  serialize(value: CreateSupportTicketRequest): any {
    return {
      ...extraProperties(value, [
        "bodyMarkdown",
        "category",
        "harborId",
        "hyperfluidVersion",
        "locale",
        "priority",
        "resourceId",
        "resourceKind",
        "route",
        "subject",
      ]),
      body_markdown: value.bodyMarkdown,
      category:
        value.category != null
          ? TicketCategorySerializer.serialize(value.category)
          : value.category,
      harbor_id: value.harborId,
      hyperfluid_version: value.hyperfluidVersion,
      locale: value.locale,
      priority:
        value.priority != null
          ? TicketPrioritySerializer.serialize(value.priority)
          : value.priority,
      resource_id: value.resourceId,
      resource_kind: value.resourceKind,
      route: value.route,
      subject: value.subject,
    };
  },
};
