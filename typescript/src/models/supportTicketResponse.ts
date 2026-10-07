// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
import { type TicketCategory, TicketCategorySerializer } from "./ticketCategory.js";
import { type TicketPriority, TicketPrioritySerializer } from "./ticketPriority.js";
import { type TicketStatus, TicketStatusSerializer } from "./ticketStatus.js";
/**
 * One ticket as the tenant sees it.
 *
 * Carries no `assigned_admin_sub`: which member of the platform team owns a
 * ticket is internal routing, and a customer learning the team's structure
 * from a ticket payload is a detail nobody asked to publish. The display name
 * on a reply is all the attribution the thread needs.
 */
export interface SupportTicketResponse {
  category: TicketCategory;
  createdAt: Date;
  createdByDisplay: string;
  createdByUserId?: string | null | undefined;
  harborId?: string | null | undefined;
  hyperfluidVersion?: string | null | undefined;
  id: string;
  lastActivityAt: Date;
  organizationId: string;
  priority: TicketPriority;
  /** Human-readable handle, `HF-<n>` — what to quote on a call. */
  reference: string;
  resourceId?: string | null | undefined;
  resourceKind?: string | null | undefined;
  status: TicketStatus;
  subject: string;
  updatedAt: Date;
}

/** Converts `SupportTicketResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const SupportTicketResponseSerializer = {
  parse(json: any): SupportTicketResponse {
    return {
      ...extraProperties(json, [
        "category",
        "created_at",
        "created_by_display",
        "created_by_user_id",
        "harbor_id",
        "hyperfluid_version",
        "id",
        "last_activity_at",
        "organization_id",
        "priority",
        "reference",
        "resource_id",
        "resource_kind",
        "status",
        "subject",
        "updated_at",
      ]),
      category: TicketCategorySerializer.parse(json["category"]),
      createdAt: parseDateTime(json["created_at"]),
      createdByDisplay: json["created_by_display"],
      createdByUserId: json["created_by_user_id"],
      harborId: json["harbor_id"],
      hyperfluidVersion: json["hyperfluid_version"],
      id: json["id"],
      lastActivityAt: parseDateTime(json["last_activity_at"]),
      organizationId: json["organization_id"],
      priority: TicketPrioritySerializer.parse(json["priority"]),
      reference: json["reference"],
      resourceId: json["resource_id"],
      resourceKind: json["resource_kind"],
      status: TicketStatusSerializer.parse(json["status"]),
      subject: json["subject"],
      updatedAt: parseDateTime(json["updated_at"]),
    };
  },

  serialize(value: SupportTicketResponse): any {
    return {
      ...extraProperties(value, [
        "category",
        "createdAt",
        "createdByDisplay",
        "createdByUserId",
        "harborId",
        "hyperfluidVersion",
        "id",
        "lastActivityAt",
        "organizationId",
        "priority",
        "reference",
        "resourceId",
        "resourceKind",
        "status",
        "subject",
        "updatedAt",
      ]),
      category: TicketCategorySerializer.serialize(value.category),
      created_at: value.createdAt,
      created_by_display: value.createdByDisplay,
      created_by_user_id: value.createdByUserId,
      harbor_id: value.harborId,
      hyperfluid_version: value.hyperfluidVersion,
      id: value.id,
      last_activity_at: value.lastActivityAt,
      organization_id: value.organizationId,
      priority: TicketPrioritySerializer.serialize(value.priority),
      reference: value.reference,
      resource_id: value.resourceId,
      resource_kind: value.resourceKind,
      status: TicketStatusSerializer.serialize(value.status),
      subject: value.subject,
      updated_at: value.updatedAt,
    };
  },
};
