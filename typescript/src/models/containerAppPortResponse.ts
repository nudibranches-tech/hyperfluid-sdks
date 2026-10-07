// this file is @generated
import { extraProperties } from "../json.js";
import { type AppProtocol, AppProtocolSerializer } from "./appProtocol.js";
import { type PortProtocol, PortProtocolSerializer } from "./portProtocol.js";
/** One port the container listens on, as returned to the UI. */
export interface ContainerAppPortResponse {
  appProtocol?: AppProtocol | null | undefined;
  containerPort: number;
  /**
   * `null` for an app still on the deprecated single-`port` form, which
   * carries no name to report.
   */
  name?: string | null | undefined;
  /** Whether public routes and the default health probe target this port. */
  primary: boolean;
  protocol: PortProtocol;
}

/** Converts `ContainerAppPortResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ContainerAppPortResponseSerializer = {
  parse(json: any): ContainerAppPortResponse {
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
      protocol: PortProtocolSerializer.parse(json["protocol"]),
    };
  },

  serialize(value: ContainerAppPortResponse): any {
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
      protocol: PortProtocolSerializer.serialize(value.protocol),
    };
  },
};
