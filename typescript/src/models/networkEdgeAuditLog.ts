// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/**
 * Audit payload for an edge of the network map that was cut or restored
 * (#5723), by an organization member from the console or a platform
 * administrator from the cockpit.
 */
export interface NetworkEdgeAuditLog {
  /**
   * The principal: `user:<uuid>`, `service_account:<uuid>` or
   * `platform_admin:<subject>`.
   */
  actor: string;
  /**
   * The declaration the cut was written to: `service_link`,
   * `public_ingress` or `internet_egress`.
   */
  declarationKind: string;
  /** The object that carries it: the service link, or the `ContainerApp`. */
  declarationName: string;
  destination: string;
  /** The stored edge the caller acted on. */
  edgeId: string;
  harbor: string;
  harborId: string;
  /** `organization` or `platform`: whose lock the cut is. */
  owner: string;
  /** The destination port, `None` for a protocol without one. */
  port?: number | null | undefined;
  protocol: string;
  /** Why, as the caller wrote it. */
  reason: string;
  /**
   * `<harbor_slug>/<declaring object name>`, named `resource_id` so the
   * audit-log API's `event->'data'->>'resource_id'` filter reaches this event.
   */
  resourceId: string;
  /** The edge's peers, as the map keys them. */
  source: string;
}

/** Converts `NetworkEdgeAuditLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const NetworkEdgeAuditLogSerializer = {
  parse(json: any, path = "$"): NetworkEdgeAuditLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "actor",
        "declaration_kind",
        "declaration_name",
        "destination",
        "edge_id",
        "harbor",
        "harbor_id",
        "owner",
        "port",
        "protocol",
        "reason",
        "resource_id",
        "source",
      ]),
      actor: decodeString(json["actor"], path, "actor"),
      declarationKind: decodeString(json["declaration_kind"], path, "declaration_kind"),
      declarationName: decodeString(json["declaration_name"], path, "declaration_name"),
      destination: decodeString(json["destination"], path, "destination"),
      edgeId: decodeString(json["edge_id"], path, "edge_id"),
      harbor: decodeString(json["harbor"], path, "harbor"),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      owner: decodeString(json["owner"], path, "owner"),
      port:
        json["port"] != null ? decodeInteger(json["port"], path, "port") : json["port"],
      protocol: decodeString(json["protocol"], path, "protocol"),
      reason: decodeString(json["reason"], path, "reason"),
      resourceId: decodeString(json["resource_id"], path, "resource_id"),
      source: decodeString(json["source"], path, "source"),
    };
  },

  serialize(value: NetworkEdgeAuditLog): any {
    return {
      ...extraProperties(value, [
        "actor",
        "declarationKind",
        "declarationName",
        "destination",
        "edgeId",
        "harbor",
        "harborId",
        "owner",
        "port",
        "protocol",
        "reason",
        "resourceId",
        "source",
      ]),
      actor: value.actor,
      declaration_kind: value.declarationKind,
      declaration_name: value.declarationName,
      destination: value.destination,
      edge_id: value.edgeId,
      harbor: value.harbor,
      harbor_id: value.harborId,
      owner: value.owner,
      port: value.port,
      protocol: value.protocol,
      reason: value.reason,
      resource_id: value.resourceId,
      source: value.source,
    };
  },
};
