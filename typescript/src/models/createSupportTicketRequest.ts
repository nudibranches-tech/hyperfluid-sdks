// this file is @generated
import { extraProperties } from "../json.js";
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
  priority?: TicketPriority | null | undefined;
  resourceId?: string | null | undefined;
  resourceKind?: string | null | undefined;
  subject: string;
}

/** Converts `CreateSupportTicketRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateSupportTicketRequestSerializer = {
  parse(json: any): CreateSupportTicketRequest {
    return {
      ...extraProperties(json, [
        "body_markdown",
        "category",
        "harbor_id",
        "hyperfluid_version",
        "priority",
        "resource_id",
        "resource_kind",
        "subject",
      ]),
      bodyMarkdown: json["body_markdown"],
      category:
        json["category"] != null
          ? TicketCategorySerializer.parse(json["category"])
          : json["category"],
      harborId: json["harbor_id"],
      hyperfluidVersion: json["hyperfluid_version"],
      priority:
        json["priority"] != null
          ? TicketPrioritySerializer.parse(json["priority"])
          : json["priority"],
      resourceId: json["resource_id"],
      resourceKind: json["resource_kind"],
      subject: json["subject"],
    };
  },

  serialize(value: CreateSupportTicketRequest): any {
    return {
      ...extraProperties(value, [
        "bodyMarkdown",
        "category",
        "harborId",
        "hyperfluidVersion",
        "priority",
        "resourceId",
        "resourceKind",
        "subject",
      ]),
      body_markdown: value.bodyMarkdown,
      category:
        value.category != null
          ? TicketCategorySerializer.serialize(value.category)
          : value.category,
      harbor_id: value.harborId,
      hyperfluid_version: value.hyperfluidVersion,
      priority:
        value.priority != null
          ? TicketPrioritySerializer.serialize(value.priority)
          : value.priority,
      resource_id: value.resourceId,
      resource_kind: value.resourceKind,
      subject: value.subject,
    };
  },
};
