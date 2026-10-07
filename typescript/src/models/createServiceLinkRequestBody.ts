// this file is @generated
import { extraProperties } from "../json.js";
import { type ServiceLinkPort, ServiceLinkPortSerializer } from "./serviceLinkPort.js";
import { type ServiceRef, ServiceRefSerializer } from "./serviceRef.js";

export interface CreateServiceLinkRequestBody {
  consumer: ServiceRef;
  target: ServiceRef;
  /**
   * Specific target ports to open. Empty ⇒ the operator resolves the default
   * (a ContainerApp's primary port, or a fixed-port kind's known port).
   */
  targetPorts?: ServiceLinkPort[] | undefined;
}

/** Converts `CreateServiceLinkRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateServiceLinkRequestBodySerializer = {
  parse(json: any): CreateServiceLinkRequestBody {
    return {
      ...extraProperties(json, ["consumer", "target", "target_ports"]),
      consumer: ServiceRefSerializer.parse(json["consumer"]),
      target: ServiceRefSerializer.parse(json["target"]),
      targetPorts:
        json["target_ports"] != null
          ? json["target_ports"].map((item: any) => ServiceLinkPortSerializer.parse(item))
          : undefined,
    };
  },

  serialize(value: CreateServiceLinkRequestBody): any {
    return {
      ...extraProperties(value, ["consumer", "target", "targetPorts"]),
      consumer: ServiceRefSerializer.serialize(value.consumer),
      target: ServiceRefSerializer.serialize(value.target),
      target_ports:
        value.targetPorts != null
          ? value.targetPorts.map((item: any) =>
              ServiceLinkPortSerializer.serialize(item)
            )
          : undefined,
    };
  },
};
