// this file is @generated
import { extraProperties } from "../json.js";
import { decodeMap, decodeObject, decodeString } from "../decode.js";
/**
 * Audit payload for an action through the Kafka data plane. The caller is the enclosing request's
 * `oauth_id`.
 */
export interface KafkaDataPlaneAuditLog {
  /** The caller as `<kind>:<console id>` (`user:<uuid>`, `service_account:<uuid>`). */
  actor: string;
  details: { [key: string]: unknown };
  /** The stable event name, e.g. `kafka.messages.read`. */
  event: string;
  harborId: string;
  organizationId: string;
  /** What was touched: the topic, the consumer group or the schema subject. */
  resource: string;
  /** The Kafka service the action went through. */
  serviceId: string;
}

/** Converts `KafkaDataPlaneAuditLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaDataPlaneAuditLogSerializer = {
  parse(json: any, path = "$"): KafkaDataPlaneAuditLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "actor",
        "details",
        "event",
        "harbor_id",
        "organization_id",
        "resource",
        "service_id",
      ]),
      actor: decodeString(json["actor"], path, "actor"),
      details: decodeMap(json["details"], path, "details", (entry: any) => entry),
      event: decodeString(json["event"], path, "event"),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      resource: decodeString(json["resource"], path, "resource"),
      serviceId: decodeString(json["service_id"], path, "service_id"),
    };
  },

  serialize(value: KafkaDataPlaneAuditLog): any {
    return {
      ...extraProperties(value, [
        "actor",
        "details",
        "event",
        "harborId",
        "organizationId",
        "resource",
        "serviceId",
      ]),
      actor: value.actor,
      details: value.details,
      event: value.event,
      harbor_id: value.harborId,
      organization_id: value.organizationId,
      resource: value.resource,
      service_id: value.serviceId,
    };
  },
};
