// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeMap,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type StreamConnectorStateDto,
  StreamConnectorStateDtoSerializer,
} from "./streamConnectorStateDto.js";
/** An edit. Not `Debug`: it carries the credentials. The kind is immutable. */
export interface UpdateStreamConnectorRequest {
  /** The whole new config of the connector's kind. */
  config?: { [key: string]: unknown } | null | undefined;
  /** Replaces the whole credential set; an empty object removes it. */
  credentials?: { [key: string]: string } | null | undefined;
  state?: StreamConnectorStateDto | null | undefined;
  /** `null` clears the override: the catalog default applies. */
  tasksMax?: number | null | undefined;
}

/** Converts `UpdateStreamConnectorRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateStreamConnectorRequestSerializer = {
  parse(json: any, path = "$"): UpdateStreamConnectorRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["config", "credentials", "state", "tasks_max"]),
      config:
        json["config"] != null
          ? decodeMap(json["config"], path, "config", (entry: any) => entry)
          : json["config"],
      credentials:
        json["credentials"] != null
          ? decodeMap(
              json["credentials"],
              path,
              "credentials",
              (entry: any, p: string, key: string) => decodeString(entry, p, key)
            )
          : json["credentials"],
      state:
        json["state"] != null
          ? StreamConnectorStateDtoSerializer.parse(
              json["state"],
              decodePath(path, "state")
            )
          : json["state"],
      tasksMax:
        json["tasks_max"] != null
          ? decodeInteger(json["tasks_max"], path, "tasks_max")
          : json["tasks_max"],
    };
  },

  serialize(value: UpdateStreamConnectorRequest): any {
    return {
      ...extraProperties(value, ["config", "credentials", "state", "tasksMax"]),
      config: value.config,
      credentials: value.credentials,
      state:
        value.state != null
          ? StreamConnectorStateDtoSerializer.serialize(value.state)
          : value.state,
      tasks_max: value.tasksMax,
    };
  },
};
