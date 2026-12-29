// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeInteger,
  decodeList,
  decodeMap,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type StreamConnectorStateDto,
  StreamConnectorStateDtoSerializer,
} from "./streamConnectorStateDto.js";
import {
  type StreamConnectorTaskResponse,
  StreamConnectorTaskResponseSerializer,
} from "./streamConnectorTaskResponse.js";

export interface StreamConnectorResponse {
  config: { [key: string]: unknown };
  /** The Kafka Connect state of the connector (`RUNNING`, `FAILED`...). */
  connectorState?: string | null | undefined;
  createdAt: Date;
  harborId: string;
  /** Whether the connector holds credentials. Their values are never returned. */
  hasCredentials: boolean;
  id: string;
  kafkaServiceId: string;
  kind: string;
  message?: string | null | undefined;
  name: string;
  organizationId: string;
  /** `Pending`, `Running`, `Paused`, `Stopped`, `Failed` or `Deleting`. */
  phase: string;
  state?: (StreamConnectorStateDto | (string & {})) | null | undefined;
  tasks: StreamConnectorTaskResponse[];
  tasksMax?: number | null | undefined;
  updatedAt: Date;
}

/** Converts `StreamConnectorResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const StreamConnectorResponseSerializer = {
  parse(json: any, path = "$"): StreamConnectorResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "config",
        "connector_state",
        "created_at",
        "harbor_id",
        "has_credentials",
        "id",
        "kafka_service_id",
        "kind",
        "message",
        "name",
        "organization_id",
        "phase",
        "state",
        "tasks",
        "tasks_max",
        "updated_at",
      ]),
      config: decodeMap(json["config"], path, "config", (entry: any) => entry),
      connectorState:
        json["connector_state"] != null
          ? decodeString(json["connector_state"], path, "connector_state")
          : json["connector_state"],
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      hasCredentials: decodeBoolean(json["has_credentials"], path, "has_credentials"),
      id: decodeString(json["id"], path, "id"),
      kafkaServiceId: decodeString(json["kafka_service_id"], path, "kafka_service_id"),
      kind: decodeString(json["kind"], path, "kind"),
      message:
        json["message"] != null
          ? decodeString(json["message"], path, "message")
          : json["message"],
      name: decodeString(json["name"], path, "name"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      phase: decodeString(json["phase"], path, "phase"),
      state:
        json["state"] != null
          ? StreamConnectorStateDtoSerializer.parse(
              json["state"],
              decodePath(path, "state")
            )
          : json["state"],
      tasks: decodeList(json["tasks"], path, "tasks", (item: any, p: string, i: number) =>
        StreamConnectorTaskResponseSerializer.parse(item, decodePath(p, i))
      ),
      tasksMax:
        json["tasks_max"] != null
          ? decodeInteger(json["tasks_max"], path, "tasks_max")
          : json["tasks_max"],
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
    };
  },

  serialize(value: StreamConnectorResponse): any {
    return {
      ...extraProperties(value, [
        "config",
        "connectorState",
        "createdAt",
        "harborId",
        "hasCredentials",
        "id",
        "kafkaServiceId",
        "kind",
        "message",
        "name",
        "organizationId",
        "phase",
        "state",
        "tasks",
        "tasksMax",
        "updatedAt",
      ]),
      config: value.config,
      connector_state: value.connectorState,
      created_at: value.createdAt,
      harbor_id: value.harborId,
      has_credentials: value.hasCredentials,
      id: value.id,
      kafka_service_id: value.kafkaServiceId,
      kind: value.kind,
      message: value.message,
      name: value.name,
      organization_id: value.organizationId,
      phase: value.phase,
      state:
        value.state != null
          ? StreamConnectorStateDtoSerializer.serialize(value.state)
          : value.state,
      tasks: value.tasks.map((item: any) =>
        StreamConnectorTaskResponseSerializer.serialize(item)
      ),
      tasks_max: value.tasksMax,
      updated_at: value.updatedAt,
    };
  },
};
