// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type AppProtocol, AppProtocolSerializer } from "./appProtocol.js";
import { type PortProtocol, PortProtocolSerializer } from "./portProtocol.js";
/** One port the container listens on, as returned to the UI. */
export interface ContainerAppPortResponse {
  appProtocol?: (AppProtocol | (string & {})) | null | undefined;
  containerPort: number;
  /**
   * `null` for an app still on the deprecated single-`port` form, which
   * carries no name to report.
   */
  name?: string | null | undefined;
  /** Whether public routes and the default health probe target this port. */
  primary: boolean;
  protocol: PortProtocol | (string & {});
}

/** Converts `ContainerAppPortResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ContainerAppPortResponseSerializer = {
  parse(json: any, path = "$"): ContainerAppPortResponse {
    decodeObject(json, path);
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
          ? AppProtocolSerializer.parse(
              json["app_protocol"],
              decodePath(path, "app_protocol")
            )
          : json["app_protocol"],
      containerPort: decodeInteger(json["container_port"], path, "container_port"),
      name:
        json["name"] != null ? decodeString(json["name"], path, "name") : json["name"],
      primary: decodeBoolean(json["primary"], path, "primary"),
      protocol: PortProtocolSerializer.parse(
        json["protocol"],
        decodePath(path, "protocol")
      ),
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
