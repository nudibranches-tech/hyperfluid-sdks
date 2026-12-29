// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type FlinkAutoscalerDto,
  FlinkAutoscalerDtoSerializer,
} from "./flinkAutoscalerDto.js";
import {
  type FlinkIcebergCatalogDto,
  FlinkIcebergCatalogDtoSerializer,
} from "./flinkIcebergCatalogDto.js";
import { type FlinkJobDto, FlinkJobDtoSerializer } from "./flinkJobDto.js";
import {
  type FlinkKafkaClientDto,
  FlinkKafkaClientDtoSerializer,
} from "./flinkKafkaClientDto.js";
import { type FlinkPostgresDto, FlinkPostgresDtoSerializer } from "./flinkPostgresDto.js";
import {
  type FlinkResourcesDto,
  FlinkResourcesDtoSerializer,
} from "./flinkResourcesDto.js";
import {
  type FlinkSavepointPolicyDto,
  FlinkSavepointPolicyDtoSerializer,
} from "./flinkSavepointPolicyDto.js";
import {
  type FlinkTaskManagerDto,
  FlinkTaskManagerDtoSerializer,
} from "./flinkTaskManagerDto.js";
/**
 * A change to a deployment. Every field that is present replaces the stored one, and an
 * explicit `null` on `autoscaler` or `savepoints` removes it; `mode`,
 * the Flink version and the image cannot change (a new version goes through the
 * `upgrade_version` action, H32).
 */
export interface UpdateFlinkHfDeploymentRequest {
  autoscaler?: FlinkAutoscalerDto | null | undefined;
  icebergCatalogs?: FlinkIcebergCatalogDto[] | null | undefined;
  job?: FlinkJobDto | null | undefined;
  jobManager?: FlinkResourcesDto | null | undefined;
  kafkaClients?: FlinkKafkaClientDto[] | null | undefined;
  postgres?: FlinkPostgresDto[] | null | undefined;
  savepoints?: FlinkSavepointPolicyDto | null | undefined;
  taskManager?: FlinkTaskManagerDto | null | undefined;
}

/** Converts `UpdateFlinkHfDeploymentRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateFlinkHfDeploymentRequestSerializer = {
  parse(json: any, path = "$"): UpdateFlinkHfDeploymentRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "autoscaler",
        "iceberg_catalogs",
        "job",
        "job_manager",
        "kafka_clients",
        "postgres",
        "savepoints",
        "task_manager",
      ]),
      autoscaler:
        json["autoscaler"] != null
          ? FlinkAutoscalerDtoSerializer.parse(
              json["autoscaler"],
              decodePath(path, "autoscaler")
            )
          : json["autoscaler"],
      icebergCatalogs:
        json["iceberg_catalogs"] != null
          ? decodeList(
              json["iceberg_catalogs"],
              path,
              "iceberg_catalogs",
              (item: any, p: string, i: number) =>
                FlinkIcebergCatalogDtoSerializer.parse(item, decodePath(p, i))
            )
          : json["iceberg_catalogs"],
      job:
        json["job"] != null
          ? FlinkJobDtoSerializer.parse(json["job"], decodePath(path, "job"))
          : json["job"],
      jobManager:
        json["job_manager"] != null
          ? FlinkResourcesDtoSerializer.parse(
              json["job_manager"],
              decodePath(path, "job_manager")
            )
          : json["job_manager"],
      kafkaClients:
        json["kafka_clients"] != null
          ? decodeList(
              json["kafka_clients"],
              path,
              "kafka_clients",
              (item: any, p: string, i: number) =>
                FlinkKafkaClientDtoSerializer.parse(item, decodePath(p, i))
            )
          : json["kafka_clients"],
      postgres:
        json["postgres"] != null
          ? decodeList(
              json["postgres"],
              path,
              "postgres",
              (item: any, p: string, i: number) =>
                FlinkPostgresDtoSerializer.parse(item, decodePath(p, i))
            )
          : json["postgres"],
      savepoints:
        json["savepoints"] != null
          ? FlinkSavepointPolicyDtoSerializer.parse(
              json["savepoints"],
              decodePath(path, "savepoints")
            )
          : json["savepoints"],
      taskManager:
        json["task_manager"] != null
          ? FlinkTaskManagerDtoSerializer.parse(
              json["task_manager"],
              decodePath(path, "task_manager")
            )
          : json["task_manager"],
    };
  },

  serialize(value: UpdateFlinkHfDeploymentRequest): any {
    return {
      ...extraProperties(value, [
        "autoscaler",
        "icebergCatalogs",
        "job",
        "jobManager",
        "kafkaClients",
        "postgres",
        "savepoints",
        "taskManager",
      ]),
      autoscaler:
        value.autoscaler != null
          ? FlinkAutoscalerDtoSerializer.serialize(value.autoscaler)
          : value.autoscaler,
      iceberg_catalogs:
        value.icebergCatalogs != null
          ? value.icebergCatalogs.map((item: any) =>
              FlinkIcebergCatalogDtoSerializer.serialize(item)
            )
          : value.icebergCatalogs,
      job: value.job != null ? FlinkJobDtoSerializer.serialize(value.job) : value.job,
      job_manager:
        value.jobManager != null
          ? FlinkResourcesDtoSerializer.serialize(value.jobManager)
          : value.jobManager,
      kafka_clients:
        value.kafkaClients != null
          ? value.kafkaClients.map((item: any) =>
              FlinkKafkaClientDtoSerializer.serialize(item)
            )
          : value.kafkaClients,
      postgres:
        value.postgres != null
          ? value.postgres.map((item: any) => FlinkPostgresDtoSerializer.serialize(item))
          : value.postgres,
      savepoints:
        value.savepoints != null
          ? FlinkSavepointPolicyDtoSerializer.serialize(value.savepoints)
          : value.savepoints,
      task_manager:
        value.taskManager != null
          ? FlinkTaskManagerDtoSerializer.serialize(value.taskManager)
          : value.taskManager,
    };
  },
};
