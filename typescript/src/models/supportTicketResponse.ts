// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodePath, decodeString } from "../decode.js";
import { type TicketCategory, TicketCategorySerializer } from "./ticketCategory.js";
import { type TicketPriority, TicketPrioritySerializer } from "./ticketPriority.js";
import { type TicketStatus, TicketStatusSerializer } from "./ticketStatus.js";
/** One ticket as the tenant sees it. */
export interface SupportTicketResponse {
  category: TicketCategory | (string & {});
  createdAt: Date;
  createdByDisplay: string;
  createdByUserId?: string | null | undefined;
  harborId?: string | null | undefined;
  hyperfluidVersion?: string | null | undefined;
  id: string;
  lastActivityAt: Date;
  locale?: string | null | undefined;
  organizationId: string;
  priority: TicketPriority | (string & {});
  /** Human-readable handle, `HF-<n>` — what to quote on a call. */
  reference: string;
  resourceId?: string | null | undefined;
  resourceKind?: string | null | undefined;
  route?: string | null | undefined;
  status: TicketStatus | (string & {});
  subject: string;
  updatedAt: Date;
}

/** Converts `SupportTicketResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const SupportTicketResponseSerializer = {
  parse(json: any, path = "$"): SupportTicketResponse {
    decodeObject(json, path);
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
        "locale",
        "organization_id",
        "priority",
        "reference",
        "resource_id",
        "resource_kind",
        "route",
        "status",
        "subject",
        "updated_at",
      ]),
      category: TicketCategorySerializer.parse(
        json["category"],
        decodePath(path, "category")
      ),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      createdByDisplay: decodeString(
        json["created_by_display"],
        path,
        "created_by_display"
      ),
      createdByUserId:
        json["created_by_user_id"] != null
          ? decodeString(json["created_by_user_id"], path, "created_by_user_id")
          : json["created_by_user_id"],
      harborId:
        json["harbor_id"] != null
          ? decodeString(json["harbor_id"], path, "harbor_id")
          : json["harbor_id"],
      hyperfluidVersion:
        json["hyperfluid_version"] != null
          ? decodeString(json["hyperfluid_version"], path, "hyperfluid_version")
          : json["hyperfluid_version"],
      id: decodeString(json["id"], path, "id"),
      lastActivityAt: decodeDateTime(json["last_activity_at"], path, "last_activity_at"),
      locale:
        json["locale"] != null
          ? decodeString(json["locale"], path, "locale")
          : json["locale"],
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      priority: TicketPrioritySerializer.parse(
        json["priority"],
        decodePath(path, "priority")
      ),
      reference: decodeString(json["reference"], path, "reference"),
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
      status: TicketStatusSerializer.parse(json["status"], decodePath(path, "status")),
      subject: decodeString(json["subject"], path, "subject"),
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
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
        "locale",
        "organizationId",
        "priority",
        "reference",
        "resourceId",
        "resourceKind",
        "route",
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
      locale: value.locale,
      organization_id: value.organizationId,
      priority: TicketPrioritySerializer.serialize(value.priority),
      reference: value.reference,
      resource_id: value.resourceId,
      resource_kind: value.resourceKind,
      route: value.route,
      status: TicketStatusSerializer.serialize(value.status),
      subject: value.subject,
      updated_at: value.updatedAt,
    };
  },
};
