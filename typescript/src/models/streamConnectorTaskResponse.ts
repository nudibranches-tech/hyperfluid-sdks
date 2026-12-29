// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";

export interface StreamConnectorTaskResponse {
  id: number;
  state: string;
  /**
   * The failure trace, redacted by the platform. Null unless the caller holds
   * `stream_connector:operate`.
   */
  trace?: string | null | undefined;
  workerId?: string | null | undefined;
}

/** Converts `StreamConnectorTaskResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const StreamConnectorTaskResponseSerializer = {
  parse(json: any, path = "$"): StreamConnectorTaskResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["id", "state", "trace", "worker_id"]),
      id: decodeInteger(json["id"], path, "id"),
      state: decodeString(json["state"], path, "state"),
      trace:
        json["trace"] != null
          ? decodeString(json["trace"], path, "trace")
          : json["trace"],
      workerId:
        json["worker_id"] != null
          ? decodeString(json["worker_id"], path, "worker_id")
          : json["worker_id"],
    };
  },

  serialize(value: StreamConnectorTaskResponse): any {
    return {
      ...extraProperties(value, ["id", "state", "trace", "workerId"]),
      id: value.id,
      state: value.state,
      trace: value.trace,
      worker_id: value.workerId,
    };
  },
};
