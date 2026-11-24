// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type ServiceLinkAuditEndpoint,
  ServiceLinkAuditEndpointSerializer,
} from "./serviceLinkAuditEndpoint.js";
/**
 * Audit payload for a service link created or deleted through the console.
 * The actor is the enclosing request's `oauth_id`; `actor_kind` says whether
 * that is a `user` or a `service_account`.
 */
export interface ServiceLinkAuditLog {
  /** `user` or `service_account`. */
  actorKind: string;
  consumer: ServiceLinkAuditEndpoint;
  harbor: string;
  harborId: string;
  /** The ServiceLink object name. */
  link: string;
  /**
   * The ports the link names, as the creator asked for them: port names
   * (`ssh`) for a virtual machine target, `<port>/<protocol>` pairs
   * otherwise. Empty when the operator resolves the default.
   */
  ports: string[];
  /**
   * What those ports resolved to when the event was recorded, as
   * `<port>/<protocol>`: against the target's declaration at create, and the
   * ports the link had opened at delete. A name can later be rebound to
   * another number, so `ports` alone does not say which port was opened.
   */
  resolvedPorts?: string[] | undefined;
  /**
   * `<harbor_slug>/<link_name>`, named `resource_id` so the audit-log API's
   * `event->'data'->>'resource_id'` filter reaches this event.
   */
  resourceId: string;
  target: ServiceLinkAuditEndpoint;
}

/** Converts `ServiceLinkAuditLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const ServiceLinkAuditLogSerializer = {
  parse(json: any, path = "$"): ServiceLinkAuditLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "actor_kind",
        "consumer",
        "harbor",
        "harbor_id",
        "link",
        "ports",
        "resolved_ports",
        "resource_id",
        "target",
      ]),
      actorKind: decodeString(json["actor_kind"], path, "actor_kind"),
      consumer: ServiceLinkAuditEndpointSerializer.parse(
        json["consumer"],
        decodePath(path, "consumer")
      ),
      harbor: decodeString(json["harbor"], path, "harbor"),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      link: decodeString(json["link"], path, "link"),
      ports: decodeList(json["ports"], path, "ports", (item: any, p: string, i: number) =>
        decodeString(item, p, i)
      ),
      resolvedPorts:
        json["resolved_ports"] != null
          ? decodeList(
              json["resolved_ports"],
              path,
              "resolved_ports",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      resourceId: decodeString(json["resource_id"], path, "resource_id"),
      target: ServiceLinkAuditEndpointSerializer.parse(
        json["target"],
        decodePath(path, "target")
      ),
    };
  },

  serialize(value: ServiceLinkAuditLog): any {
    return {
      ...extraProperties(value, [
        "actorKind",
        "consumer",
        "harbor",
        "harborId",
        "link",
        "ports",
        "resolvedPorts",
        "resourceId",
        "target",
      ]),
      actor_kind: value.actorKind,
      consumer: ServiceLinkAuditEndpointSerializer.serialize(value.consumer),
      harbor: value.harbor,
      harbor_id: value.harborId,
      link: value.link,
      ports: value.ports,
      resolved_ports: value.resolvedPorts,
      resource_id: value.resourceId,
      target: ServiceLinkAuditEndpointSerializer.serialize(value.target),
    };
  },
};
