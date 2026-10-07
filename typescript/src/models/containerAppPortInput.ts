// this file is @generated
import { extraProperties } from "../json.js";
import { type AppProtocol, AppProtocolSerializer } from "./appProtocol.js";
import { type PortProtocol, PortProtocolSerializer } from "./portProtocol.js";
/** One port the container listens on. */
export interface ContainerAppPortInput {
  appProtocol?: AppProtocol | null | undefined;
  /** Port the container listens on. */
  containerPort: number;
  /**
   * Name of the port, unique within the app, e.g. `http` or `metrics`.
   * DNS-1123 label, at most 15 characters (a Kubernetes `ServicePort.name`).
   */
  name: string;
  /**
   * Marks the port that public routes and the default health probe target.
   * Optional when the app declares a single port with an `app_protocol`.
   */
  primary?: boolean | undefined;
  protocol?: PortProtocol | undefined;
}

/** Converts `ContainerAppPortInput` values from (`parse`) and to (`serialize`) their JSON form. */
export const ContainerAppPortInputSerializer = {
  parse(json: any): ContainerAppPortInput {
    return {
      ...extraProperties(json, [
        "app_protocol",
        "container_port",
        "name",
        "primary",
        "protocol",
      ]),
      appProtocol:
        json["app_protocol"] != null
          ? AppProtocolSerializer.parse(json["app_protocol"])
          : json["app_protocol"],
      containerPort: json["container_port"],
      name: json["name"],
      primary: json["primary"],
      protocol:
        json["protocol"] != null
          ? PortProtocolSerializer.parse(json["protocol"])
          : undefined,
    };
  },

  serialize(value: ContainerAppPortInput): any {
    return {
      ...extraProperties(value, [
        "appProtocol",
        "containerPort",
        "name",
        "primary",
        "protocol",
      ]),
      app_protocol:
        value.appProtocol != null
          ? AppProtocolSerializer.serialize(value.appProtocol)
          : value.appProtocol,
      container_port: value.containerPort,
      name: value.name,
      primary: value.primary,
      protocol:
        value.protocol != null
          ? PortProtocolSerializer.serialize(value.protocol)
          : undefined,
    };
  },
};
