// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type ReplicationTaskResponse,
  ReplicationTaskResponseSerializer,
} from "./replicationTaskResponse.js";
/** One MirrorMaker 2 connector of the replication. */
export interface ReplicationConnectorResponse {
  name: string;
  /** The Connect state of the connector (`RUNNING`, `FAILED`, ...). */
  state: string;
  tasks: ReplicationTaskResponse[];
}

/** Converts `ReplicationConnectorResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ReplicationConnectorResponseSerializer = {
  parse(json: any, path = "$"): ReplicationConnectorResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["name", "state", "tasks"]),
      name: decodeString(json["name"], path, "name"),
      state: decodeString(json["state"], path, "state"),
      tasks: decodeList(json["tasks"], path, "tasks", (item: any, p: string, i: number) =>
        ReplicationTaskResponseSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: ReplicationConnectorResponse): any {
    return {
      ...extraProperties(value, ["name", "state", "tasks"]),
      name: value.name,
      state: value.state,
      tasks: value.tasks.map((item: any) =>
        ReplicationTaskResponseSerializer.serialize(item)
      ),
    };
  },
};
