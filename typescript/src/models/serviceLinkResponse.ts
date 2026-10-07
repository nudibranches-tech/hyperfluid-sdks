// this file is @generated
import { extraProperties } from "../json.js";
import { type HarborRef, HarborRefSerializer } from "./harborRef.js";
import { type ServiceLinkPort, ServiceLinkPortSerializer } from "./serviceLinkPort.js";
import { type ServiceRef, ServiceRefSerializer } from "./serviceRef.js";
/**
 * A service link as surfaced to the console UI. Built directly from the CRD —
 * there is no database row (links are pure custom resources).
 */
export interface ServiceLinkResponse {
  consumer: ServiceRef;
  harbor: HarborRef;
  /** The CRD object name (also the link's identifier within a harbor). */
  name: string;
  /**
   * The `(port, protocol)` pairs the operator opened for this link; empty
   * until it has reconciled.
   */
  ports: ServiceLinkPort[];
  /** Aggregate readiness from the CRD status conditions. */
  ready: boolean;
  target: ServiceRef;
}

/** Converts `ServiceLinkResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ServiceLinkResponseSerializer = {
  parse(json: any): ServiceLinkResponse {
    return {
      ...extraProperties(json, [
        "consumer",
        "harbor",
        "name",
        "ports",
        "ready",
        "target",
      ]),
      consumer: ServiceRefSerializer.parse(json["consumer"]),
      harbor: HarborRefSerializer.parse(json["harbor"]),
      name: json["name"],
      ports: json["ports"].map((item: any) => ServiceLinkPortSerializer.parse(item)),
      ready: json["ready"],
      target: ServiceRefSerializer.parse(json["target"]),
    };
  },

  serialize(value: ServiceLinkResponse): any {
    return {
      ...extraProperties(value, [
        "consumer",
        "harbor",
        "name",
        "ports",
        "ready",
        "target",
      ]),
      consumer: ServiceRefSerializer.serialize(value.consumer),
      harbor: HarborRefSerializer.serialize(value.harbor),
      name: value.name,
      ports: value.ports.map((item: any) => ServiceLinkPortSerializer.serialize(item)),
      ready: value.ready,
      target: ServiceRefSerializer.serialize(value.target),
    };
  },
};
