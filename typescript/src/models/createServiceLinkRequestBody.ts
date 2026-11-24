// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type ServiceLinkPort, ServiceLinkPortSerializer } from "./serviceLinkPort.js";
import { type ServiceRef, ServiceRefSerializer } from "./serviceRef.js";

export interface CreateServiceLinkRequestBody {
  consumer: ServiceRef;
  target: ServiceRef;
  /**
   * The ports of a virtual machine target this link opens, by the names the
   * VM declares them under. A virtual machine target needs this or a
   * non-empty `target_ports`: a link opens the explicit list it was created
   * with, never every declared port and never one declared later.
   */
  targetPortNames?: string[] | undefined;
  /**
   * Specific target ports to open. Empty ⇒ the operator resolves the default
   * (a ContainerApp's primary port, or a fixed-port kind's known port).
   */
  targetPorts?: ServiceLinkPort[] | undefined;
}

/** Converts `CreateServiceLinkRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateServiceLinkRequestBodySerializer = {
  parse(json: any, path = "$"): CreateServiceLinkRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "consumer",
        "target",
        "target_port_names",
        "target_ports",
      ]),
      consumer: ServiceRefSerializer.parse(
        json["consumer"],
        decodePath(path, "consumer")
      ),
      target: ServiceRefSerializer.parse(json["target"], decodePath(path, "target")),
      targetPortNames:
        json["target_port_names"] != null
          ? decodeList(
              json["target_port_names"],
              path,
              "target_port_names",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      targetPorts:
        json["target_ports"] != null
          ? decodeList(
              json["target_ports"],
              path,
              "target_ports",
              (item: any, p: string, i: number) =>
                ServiceLinkPortSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
    };
  },

  serialize(value: CreateServiceLinkRequestBody): any {
    return {
      ...extraProperties(value, ["consumer", "target", "targetPortNames", "targetPorts"]),
      consumer: ServiceRefSerializer.serialize(value.consumer),
      target: ServiceRefSerializer.serialize(value.target),
      target_port_names: value.targetPortNames,
      target_ports:
        value.targetPorts != null
          ? value.targetPorts.map((item: any) =>
              ServiceLinkPortSerializer.serialize(item)
            )
          : undefined,
    };
  },
};
