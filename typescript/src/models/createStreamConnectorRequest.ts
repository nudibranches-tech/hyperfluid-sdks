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
/** A create. Not `Debug`: it carries the credentials. */
export interface CreateStreamConnectorRequest {
  /** The config of the kind: `{"<member>": {...}}`, exactly the member the kind names. */
  config: { [key: string]: unknown };
  /**
   * Secret values (`token`, `username`, `password` as the kind allows). Never
   * returned.
   */
  credentials?: { [key: string]: string } | null | undefined;
  kafkaServiceId: string;
  /** A kind of the catalog (`GET .../stream-connectors/catalog`). Immutable. */
  kind: string;
  /** A DNS label, unique in the environment. */
  name: string;
  state?: StreamConnectorStateDto | null | undefined;
  /** At most the catalog maximum of the kind. Absent: the catalog default. */
  tasksMax?: number | null | undefined;
}

/** Converts `CreateStreamConnectorRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateStreamConnectorRequestSerializer = {
  parse(json: any, path = "$"): CreateStreamConnectorRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "config",
        "credentials",
        "kafka_service_id",
        "kind",
        "name",
        "state",
        "tasks_max",
      ]),
      config: decodeMap(json["config"], path, "config", (entry: any) => entry),
      credentials:
        json["credentials"] != null
          ? decodeMap(
              json["credentials"],
              path,
              "credentials",
              (entry: any, p: string, key: string) => decodeString(entry, p, key)
            )
          : json["credentials"],
      kafkaServiceId: decodeString(json["kafka_service_id"], path, "kafka_service_id"),
      kind: decodeString(json["kind"], path, "kind"),
      name: decodeString(json["name"], path, "name"),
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

  serialize(value: CreateStreamConnectorRequest): any {
    return {
      ...extraProperties(value, [
        "config",
        "credentials",
        "kafkaServiceId",
        "kind",
        "name",
        "state",
        "tasksMax",
      ]),
      config: value.config,
      credentials: value.credentials,
      kafka_service_id: value.kafkaServiceId,
      kind: value.kind,
      name: value.name,
      state:
        value.state != null
          ? StreamConnectorStateDtoSerializer.serialize(value.state)
          : value.state,
      tasks_max: value.tasksMax,
    };
  },
};
