// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeInteger,
  decodeMap,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type FlinkDeploymentModeDto,
  FlinkDeploymentModeDtoSerializer,
} from "./flinkDeploymentModeDto.js";

export interface FlinkHfDeploymentResponse {
  createdAt: Date;
  createdBy?: string | null | undefined;
  harborId: string;
  id: string;
  jobState?: string | null | undefined;
  lastCheckpointAt?: Date | null | undefined;
  lastSavepointPath?: string | null | undefined;
  lifecycleState?: string | null | undefined;
  message?: string | null | undefined;
  mode: FlinkDeploymentModeDto | (string & {});
  name: string;
  organizationId: string;
  phase: string;
  ramMib: number;
  /** The request as it was sent: no default is added to it. */
  spec: { [key: string]: unknown };
  updatedAt: Date;
  /**
   * The footprint counted against the organization's compute quota, at the deployment's
   * ceiling.
   */
  vcpuMillis: number;
}

/** Converts `FlinkHfDeploymentResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const FlinkHfDeploymentResponseSerializer = {
  parse(json: any, path = "$"): FlinkHfDeploymentResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "created_at",
        "created_by",
        "harbor_id",
        "id",
        "job_state",
        "last_checkpoint_at",
        "last_savepoint_path",
        "lifecycle_state",
        "message",
        "mode",
        "name",
        "organization_id",
        "phase",
        "ram_mib",
        "spec",
        "updated_at",
        "vcpu_millis",
      ]),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      createdBy:
        json["created_by"] != null
          ? decodeString(json["created_by"], path, "created_by")
          : json["created_by"],
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      id: decodeString(json["id"], path, "id"),
      jobState:
        json["job_state"] != null
          ? decodeString(json["job_state"], path, "job_state")
          : json["job_state"],
      lastCheckpointAt:
        json["last_checkpoint_at"] != null
          ? decodeDateTime(json["last_checkpoint_at"], path, "last_checkpoint_at")
          : json["last_checkpoint_at"],
      lastSavepointPath:
        json["last_savepoint_path"] != null
          ? decodeString(json["last_savepoint_path"], path, "last_savepoint_path")
          : json["last_savepoint_path"],
      lifecycleState:
        json["lifecycle_state"] != null
          ? decodeString(json["lifecycle_state"], path, "lifecycle_state")
          : json["lifecycle_state"],
      message:
        json["message"] != null
          ? decodeString(json["message"], path, "message")
          : json["message"],
      mode: FlinkDeploymentModeDtoSerializer.parse(
        json["mode"],
        decodePath(path, "mode")
      ),
      name: decodeString(json["name"], path, "name"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      phase: decodeString(json["phase"], path, "phase"),
      ramMib: decodeInteger(json["ram_mib"], path, "ram_mib"),
      spec: decodeMap(json["spec"], path, "spec", (entry: any) => entry),
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
      vcpuMillis: decodeInteger(json["vcpu_millis"], path, "vcpu_millis"),
    };
  },

  serialize(value: FlinkHfDeploymentResponse): any {
    return {
      ...extraProperties(value, [
        "createdAt",
        "createdBy",
        "harborId",
        "id",
        "jobState",
        "lastCheckpointAt",
        "lastSavepointPath",
        "lifecycleState",
        "message",
        "mode",
        "name",
        "organizationId",
        "phase",
        "ramMib",
        "spec",
        "updatedAt",
        "vcpuMillis",
      ]),
      created_at: value.createdAt,
      created_by: value.createdBy,
      harbor_id: value.harborId,
      id: value.id,
      job_state: value.jobState,
      last_checkpoint_at: value.lastCheckpointAt,
      last_savepoint_path: value.lastSavepointPath,
      lifecycle_state: value.lifecycleState,
      message: value.message,
      mode: FlinkDeploymentModeDtoSerializer.serialize(value.mode),
      name: value.name,
      organization_id: value.organizationId,
      phase: value.phase,
      ram_mib: value.ramMib,
      spec: value.spec,
      updated_at: value.updatedAt,
      vcpu_millis: value.vcpuMillis,
    };
  },
};
