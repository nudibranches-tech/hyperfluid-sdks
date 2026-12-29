// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeInteger,
  decodeObject,
  decodeString,
} from "../decode.js";

export interface FlinkCheckpointDto {
  endToEndDurationMs?: number | null | undefined;
  externalPath?: string | null | undefined;
  id: number;
  isSavepoint: boolean;
  latestAckTime?: Date | null | undefined;
  stateSizeBytes?: number | null | undefined;
  status: string;
  triggerTime?: Date | null | undefined;
}

/** Converts `FlinkCheckpointDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const FlinkCheckpointDtoSerializer = {
  parse(json: any, path = "$"): FlinkCheckpointDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "end_to_end_duration_ms",
        "external_path",
        "id",
        "is_savepoint",
        "latest_ack_time",
        "state_size_bytes",
        "status",
        "trigger_time",
      ]),
      endToEndDurationMs:
        json["end_to_end_duration_ms"] != null
          ? decodeInteger(json["end_to_end_duration_ms"], path, "end_to_end_duration_ms")
          : json["end_to_end_duration_ms"],
      externalPath:
        json["external_path"] != null
          ? decodeString(json["external_path"], path, "external_path")
          : json["external_path"],
      id: decodeInteger(json["id"], path, "id"),
      isSavepoint: decodeBoolean(json["is_savepoint"], path, "is_savepoint"),
      latestAckTime:
        json["latest_ack_time"] != null
          ? decodeDateTime(json["latest_ack_time"], path, "latest_ack_time")
          : json["latest_ack_time"],
      stateSizeBytes:
        json["state_size_bytes"] != null
          ? decodeInteger(json["state_size_bytes"], path, "state_size_bytes")
          : json["state_size_bytes"],
      status: decodeString(json["status"], path, "status"),
      triggerTime:
        json["trigger_time"] != null
          ? decodeDateTime(json["trigger_time"], path, "trigger_time")
          : json["trigger_time"],
    };
  },

  serialize(value: FlinkCheckpointDto): any {
    return {
      ...extraProperties(value, [
        "endToEndDurationMs",
        "externalPath",
        "id",
        "isSavepoint",
        "latestAckTime",
        "stateSizeBytes",
        "status",
        "triggerTime",
      ]),
      end_to_end_duration_ms: value.endToEndDurationMs,
      external_path: value.externalPath,
      id: value.id,
      is_savepoint: value.isSavepoint,
      latest_ack_time: value.latestAckTime,
      state_size_bytes: value.stateSizeBytes,
      status: value.status,
      trigger_time: value.triggerTime,
    };
  },
};
