// this file is @generated
import { extraProperties, pickProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
import {
  type FlinkDeploymentSpecDto,
  FlinkDeploymentSpecDtoSerializer,
} from "./flinkDeploymentSpecDto.js";

export interface CreateFlinkHfDeploymentRequest extends FlinkDeploymentSpecDto {
  /** Lowercase letters, digits and `-`, at most 40 characters; may not start with `hf-`. */
  name: string;
}

/** Converts `CreateFlinkHfDeploymentRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateFlinkHfDeploymentRequestSerializer = {
  parse(json: any, path = "$"): CreateFlinkHfDeploymentRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "name",
        "autoscaler",
        "flink_version",
        "iceberg_catalogs",
        "image",
        "job",
        "job_manager",
        "kafka_clients",
        "mode",
        "postgres",
        "savepoints",
        "sql_gateway",
        "task_manager",
      ]),
      ...pickProperties(FlinkDeploymentSpecDtoSerializer.parse(json, path), [
        "autoscaler",
        "flinkVersion",
        "icebergCatalogs",
        "image",
        "job",
        "jobManager",
        "kafkaClients",
        "mode",
        "postgres",
        "savepoints",
        "sqlGateway",
        "taskManager",
      ]),
      name: decodeString(json["name"], path, "name"),
    };
  },

  serialize(value: CreateFlinkHfDeploymentRequest): any {
    return {
      ...extraProperties(value, [
        "name",
        "autoscaler",
        "flinkVersion",
        "icebergCatalogs",
        "image",
        "job",
        "jobManager",
        "kafkaClients",
        "mode",
        "postgres",
        "savepoints",
        "sqlGateway",
        "taskManager",
      ]),
      ...pickProperties(FlinkDeploymentSpecDtoSerializer.serialize(value), [
        "autoscaler",
        "flink_version",
        "iceberg_catalogs",
        "image",
        "job",
        "job_manager",
        "kafka_clients",
        "mode",
        "postgres",
        "savepoints",
        "sql_gateway",
        "task_manager",
      ]),
      name: value.name,
    };
  },
};
