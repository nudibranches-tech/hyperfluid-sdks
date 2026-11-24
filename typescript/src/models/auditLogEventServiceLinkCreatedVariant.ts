// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type ServiceLinkAuditLog,
  ServiceLinkAuditLogSerializer,
} from "./serviceLinkAuditLog.js";
/**
 * A principal opened a path between two services of an environment by
 * creating a ServiceLink through the console (ADR-0061 D-Z). The decision
 * log alone cannot tell a create from a delete, nor who the grant named.
 */
export interface AuditLogEventServiceLinkCreatedVariant {
  data: ServiceLinkAuditLog;
  type: "service_link_created";
}

/** Converts `AuditLogEventServiceLinkCreatedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventServiceLinkCreatedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventServiceLinkCreatedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: ServiceLinkAuditLogSerializer.parse(json["data"], decodePath(path, "data")),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "service_link_created")
          : "service_link_created",
    };
  },

  serialize(value: AuditLogEventServiceLinkCreatedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: ServiceLinkAuditLogSerializer.serialize(value.data),
      type: value.type ?? "service_link_created",
    };
  },
};
