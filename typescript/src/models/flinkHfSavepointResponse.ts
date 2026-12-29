// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type FlinkSavepointTriggerDto,
  FlinkSavepointTriggerDtoSerializer,
} from "./flinkSavepointTriggerDto.js";

export interface FlinkHfSavepointResponse {
  completedAt?: Date | null | undefined;
  createdAt: Date;
  createdBy?: string | null | undefined;
  /** Absent once the deployment is deleted: the savepoint stays and can be restored from. */
  deploymentId?: string | null | undefined;
  deploymentName: string;
  harborId: string;
  id: string;
  message?: string | null | undefined;
  name?: string | null | undefined;
  organizationId: string;
  path?: string | null | undefined;
  phase: string;
  trigger: FlinkSavepointTriggerDto | (string & {});
  updatedAt: Date;
}

/** Converts `FlinkHfSavepointResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const FlinkHfSavepointResponseSerializer = {
  parse(json: any, path = "$"): FlinkHfSavepointResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "completed_at",
        "created_at",
        "created_by",
        "deployment_id",
        "deployment_name",
        "harbor_id",
        "id",
        "message",
        "name",
        "organization_id",
        "path",
        "phase",
        "trigger",
        "updated_at",
      ]),
      completedAt:
        json["completed_at"] != null
          ? decodeDateTime(json["completed_at"], path, "completed_at")
          : json["completed_at"],
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      createdBy:
        json["created_by"] != null
          ? decodeString(json["created_by"], path, "created_by")
          : json["created_by"],
      deploymentId:
        json["deployment_id"] != null
          ? decodeString(json["deployment_id"], path, "deployment_id")
          : json["deployment_id"],
      deploymentName: decodeString(json["deployment_name"], path, "deployment_name"),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      id: decodeString(json["id"], path, "id"),
      message:
        json["message"] != null
          ? decodeString(json["message"], path, "message")
          : json["message"],
      name:
        json["name"] != null ? decodeString(json["name"], path, "name") : json["name"],
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      path:
        json["path"] != null ? decodeString(json["path"], path, "path") : json["path"],
      phase: decodeString(json["phase"], path, "phase"),
      trigger: FlinkSavepointTriggerDtoSerializer.parse(
        json["trigger"],
        decodePath(path, "trigger")
      ),
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
    };
  },

  serialize(value: FlinkHfSavepointResponse): any {
    return {
      ...extraProperties(value, [
        "completedAt",
        "createdAt",
        "createdBy",
        "deploymentId",
        "deploymentName",
        "harborId",
        "id",
        "message",
        "name",
        "organizationId",
        "path",
        "phase",
        "trigger",
        "updatedAt",
      ]),
      completed_at: value.completedAt,
      created_at: value.createdAt,
      created_by: value.createdBy,
      deployment_id: value.deploymentId,
      deployment_name: value.deploymentName,
      harbor_id: value.harborId,
      id: value.id,
      message: value.message,
      name: value.name,
      organization_id: value.organizationId,
      path: value.path,
      phase: value.phase,
      trigger: FlinkSavepointTriggerDtoSerializer.serialize(value.trigger),
      updated_at: value.updatedAt,
    };
  },
};
