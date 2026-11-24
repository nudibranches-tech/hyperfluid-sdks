// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type ServiceLinkAuditLog,
  ServiceLinkAuditLogSerializer,
} from "./serviceLinkAuditLog.js";
/** A principal closed such a path. */
export interface AuditLogEventServiceLinkDeletedVariant {
  data: ServiceLinkAuditLog;
  type: "service_link_deleted";
}

/** Converts `AuditLogEventServiceLinkDeletedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventServiceLinkDeletedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventServiceLinkDeletedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: ServiceLinkAuditLogSerializer.parse(json["data"], decodePath(path, "data")),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "service_link_deleted")
          : "service_link_deleted",
    };
  },

  serialize(value: AuditLogEventServiceLinkDeletedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: ServiceLinkAuditLogSerializer.serialize(value.data),
      type: value.type ?? "service_link_deleted",
    };
  },
};
