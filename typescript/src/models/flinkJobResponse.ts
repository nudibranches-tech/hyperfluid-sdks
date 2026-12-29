// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type FlinkJobTasksDto, FlinkJobTasksDtoSerializer } from "./flinkJobTasksDto.js";
/** The deployment's current job: the live one, else the most recently changed. */
export interface FlinkJobResponse {
  durationMs?: number | null | undefined;
  endTime?: Date | null | undefined;
  jobId: string;
  name: string;
  startTime?: Date | null | undefined;
  /** The Flink job status (`RUNNING`, `FAILED`, ...), or `UNKNOWN`. */
  state: string;
  tasks: FlinkJobTasksDto;
}

/** Converts `FlinkJobResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const FlinkJobResponseSerializer = {
  parse(json: any, path = "$"): FlinkJobResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "duration_ms",
        "end_time",
        "job_id",
        "name",
        "start_time",
        "state",
        "tasks",
      ]),
      durationMs:
        json["duration_ms"] != null
          ? decodeInteger(json["duration_ms"], path, "duration_ms")
          : json["duration_ms"],
      endTime:
        json["end_time"] != null
          ? decodeDateTime(json["end_time"], path, "end_time")
          : json["end_time"],
      jobId: decodeString(json["job_id"], path, "job_id"),
      name: decodeString(json["name"], path, "name"),
      startTime:
        json["start_time"] != null
          ? decodeDateTime(json["start_time"], path, "start_time")
          : json["start_time"],
      state: decodeString(json["state"], path, "state"),
      tasks: FlinkJobTasksDtoSerializer.parse(json["tasks"], decodePath(path, "tasks")),
    };
  },

  serialize(value: FlinkJobResponse): any {
    return {
      ...extraProperties(value, [
        "durationMs",
        "endTime",
        "jobId",
        "name",
        "startTime",
        "state",
        "tasks",
      ]),
      duration_ms: value.durationMs,
      end_time: value.endTime,
      job_id: value.jobId,
      name: value.name,
      start_time: value.startTime,
      state: value.state,
      tasks: FlinkJobTasksDtoSerializer.serialize(value.tasks),
    };
  },
};
