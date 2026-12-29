// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type PipelineRunStatus,
  PipelineRunStatusSerializer,
} from "./pipelineRunStatus.js";

export interface PipelineRun {
  averageStepDurationMillis: number;
  createdAt: Date;
  failures: number;
  filesProcessed: number;
  filesScanned: number;
  /**
   * The run still says `Running` but stopped sending heartbeats long enough
   * ago that the console has given its in-flight references to someone
   * else.
   */
  heartbeatLost?: boolean | undefined;
  id: string;
  lastHeartbeatAt: Date;
  organizationId: string;
  pipelineId: string;
  /**
   * Name of the pod that executed the run, reported by the executor via the
   * downward API. Scopes the run's log query to that pod's collected stream; absent falls back to the console-written stream.
   */
  podName?: string | null | undefined;
  runDurationMillis: number;
  status: PipelineRunStatus | (string & {});
  updatedAt: Date;
}

/** Converts `PipelineRun` values from (`parse`) and to (`serialize`) their JSON form. */
export const PipelineRunSerializer = {
  parse(json: any, path = "$"): PipelineRun {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "average_step_duration_millis",
        "created_at",
        "failures",
        "files_processed",
        "files_scanned",
        "heartbeat_lost",
        "id",
        "last_heartbeat_at",
        "organization_id",
        "pipeline_id",
        "pod_name",
        "run_duration_millis",
        "status",
        "updated_at",
      ]),
      averageStepDurationMillis: decodeInteger(
        json["average_step_duration_millis"],
        path,
        "average_step_duration_millis"
      ),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      failures: decodeInteger(json["failures"], path, "failures"),
      filesProcessed: decodeInteger(json["files_processed"], path, "files_processed"),
      filesScanned: decodeInteger(json["files_scanned"], path, "files_scanned"),
      heartbeatLost:
        json["heartbeat_lost"] != null
          ? decodeBoolean(json["heartbeat_lost"], path, "heartbeat_lost")
          : undefined,
      id: decodeString(json["id"], path, "id"),
      lastHeartbeatAt: decodeDateTime(
        json["last_heartbeat_at"],
        path,
        "last_heartbeat_at"
      ),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      pipelineId: decodeString(json["pipeline_id"], path, "pipeline_id"),
      podName:
        json["pod_name"] != null
          ? decodeString(json["pod_name"], path, "pod_name")
          : json["pod_name"],
      runDurationMillis: decodeInteger(
        json["run_duration_millis"],
        path,
        "run_duration_millis"
      ),
      status: PipelineRunStatusSerializer.parse(
        json["status"],
        decodePath(path, "status")
      ),
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
    };
  },

  serialize(value: PipelineRun): any {
    return {
      ...extraProperties(value, [
        "averageStepDurationMillis",
        "createdAt",
        "failures",
        "filesProcessed",
        "filesScanned",
        "heartbeatLost",
        "id",
        "lastHeartbeatAt",
        "organizationId",
        "pipelineId",
        "podName",
        "runDurationMillis",
        "status",
        "updatedAt",
      ]),
      average_step_duration_millis: value.averageStepDurationMillis,
      created_at: value.createdAt,
      failures: value.failures,
      files_processed: value.filesProcessed,
      files_scanned: value.filesScanned,
      heartbeat_lost: value.heartbeatLost,
      id: value.id,
      last_heartbeat_at: value.lastHeartbeatAt,
      organization_id: value.organizationId,
      pipeline_id: value.pipelineId,
      pod_name: value.podName,
      run_duration_millis: value.runDurationMillis,
      status: PipelineRunStatusSerializer.serialize(value.status),
      updated_at: value.updatedAt,
    };
  },
};
