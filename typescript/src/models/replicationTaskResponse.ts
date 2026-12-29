// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/** One task of a MirrorMaker 2 connector. */
export interface ReplicationTaskResponse {
  id: number;
  /** The Connect state (`RUNNING`, `FAILED`, `PAUSED`, `UNASSIGNED`). */
  state: string;
  /**
   * The failure trace, redacted by the platform. Null unless the caller holds
   * `kafka_hf_replication:update`, and always null in a list.
   */
  trace?: string | null | undefined;
}

/** Converts `ReplicationTaskResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ReplicationTaskResponseSerializer = {
  parse(json: any, path = "$"): ReplicationTaskResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["id", "state", "trace"]),
      id: decodeInteger(json["id"], path, "id"),
      state: decodeString(json["state"], path, "state"),
      trace:
        json["trace"] != null
          ? decodeString(json["trace"], path, "trace")
          : json["trace"],
    };
  },

  serialize(value: ReplicationTaskResponse): any {
    return {
      ...extraProperties(value, ["id", "state", "trace"]),
      id: value.id,
      state: value.state,
      trace: value.trace,
    };
  },
};
