// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type HarborRef, HarborRefSerializer } from "./harborRef.js";
import { type ServiceLinkPort, ServiceLinkPortSerializer } from "./serviceLinkPort.js";
import { type ServiceRef, ServiceRefSerializer } from "./serviceRef.js";
/** A service link as surfaced to the console UI. */
export interface ServiceLinkResponse {
  consumer: ServiceRef;
  harbor: HarborRef;
  /**
   * Name of the link, its identifier within an environment. Empty when the caller may not read
   * one of the two ends, since it can spell it.
   */
  name: string;
  /** The `(port, protocol)` pairs opened for this link; empty until the link is applied. */
  ports: ServiceLinkPort[];
  /** Whether the link is ready. */
  ready: boolean;
  target: ServiceRef;
  /**
   * The virtual machine ports the link was created to open, by name. Set on
   * the create response only: the list and the environment map are served
   * from the read model, which projects the resolved `ports` below and not
   * the request.
   */
  targetPortNames: string[];
}

/** Converts `ServiceLinkResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ServiceLinkResponseSerializer = {
  parse(json: any, path = "$"): ServiceLinkResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "consumer",
        "harbor",
        "name",
        "ports",
        "ready",
        "target",
        "target_port_names",
      ]),
      consumer: ServiceRefSerializer.parse(
        json["consumer"],
        decodePath(path, "consumer")
      ),
      harbor: HarborRefSerializer.parse(json["harbor"], decodePath(path, "harbor")),
      name: decodeString(json["name"], path, "name"),
      ports: decodeList(json["ports"], path, "ports", (item: any, p: string, i: number) =>
        ServiceLinkPortSerializer.parse(item, decodePath(p, i))
      ),
      ready: decodeBoolean(json["ready"], path, "ready"),
      target: ServiceRefSerializer.parse(json["target"], decodePath(path, "target")),
      targetPortNames: decodeList(
        json["target_port_names"],
        path,
        "target_port_names",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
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
        "targetPortNames",
      ]),
      consumer: ServiceRefSerializer.serialize(value.consumer),
      harbor: HarborRefSerializer.serialize(value.harbor),
      name: value.name,
      ports: value.ports.map((item: any) => ServiceLinkPortSerializer.serialize(item)),
      ready: value.ready,
      target: ServiceRefSerializer.serialize(value.target),
      target_port_names: value.targetPortNames,
    };
  },
};
