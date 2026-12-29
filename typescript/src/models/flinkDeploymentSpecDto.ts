// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type FlinkAutoscalerDto,
  FlinkAutoscalerDtoSerializer,
} from "./flinkAutoscalerDto.js";
import {
  type FlinkDeploymentModeDto,
  FlinkDeploymentModeDtoSerializer,
} from "./flinkDeploymentModeDto.js";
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
/** What a deployment asks for. Stored verbatim as the row's `spec`. */
export interface FlinkDeploymentSpecDto {
  autoscaler?: FlinkAutoscalerDto | null | undefined;
  /**
   * A Flink version (`v2_2`). Absent: the platform's, resolved by the platform and then
   * kept for the life of the deployment.
   */
  flinkVersion?: string | null | undefined;
  icebergCatalogs?: FlinkIcebergCatalogDto[] | undefined;
  /** Needs `flink_version`. Absent: the platform's image of the version. */
  image?: string | null | undefined;
  job?: FlinkJobDto | null | undefined;
  jobManager: FlinkResourcesDto;
  kafkaClients?: FlinkKafkaClientDto[] | undefined;
  mode: FlinkDeploymentModeDto;
  postgres?: FlinkPostgresDto[] | undefined;
  savepoints?: FlinkSavepointPolicyDto | null | undefined;
  /** A `session` deployment only. */
  sqlGateway?: boolean | null | undefined;
  taskManager: FlinkTaskManagerDto;
}

/** Converts `FlinkDeploymentSpecDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const FlinkDeploymentSpecDtoSerializer = {
  parse(json: any, path = "$"): FlinkDeploymentSpecDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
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
      autoscaler:
        json["autoscaler"] != null
          ? FlinkAutoscalerDtoSerializer.parse(
              json["autoscaler"],
              decodePath(path, "autoscaler")
            )
          : json["autoscaler"],
      flinkVersion:
        json["flink_version"] != null
          ? decodeString(json["flink_version"], path, "flink_version")
          : json["flink_version"],
      icebergCatalogs:
        json["iceberg_catalogs"] != null
          ? decodeList(
              json["iceberg_catalogs"],
              path,
              "iceberg_catalogs",
              (item: any, p: string, i: number) =>
                FlinkIcebergCatalogDtoSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      image:
        json["image"] != null
          ? decodeString(json["image"], path, "image")
          : json["image"],
      job:
        json["job"] != null
          ? FlinkJobDtoSerializer.parse(json["job"], decodePath(path, "job"))
          : json["job"],
      jobManager: FlinkResourcesDtoSerializer.parse(
        json["job_manager"],
        decodePath(path, "job_manager")
      ),
      kafkaClients:
        json["kafka_clients"] != null
          ? decodeList(
              json["kafka_clients"],
              path,
              "kafka_clients",
              (item: any, p: string, i: number) =>
                FlinkKafkaClientDtoSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      mode: FlinkDeploymentModeDtoSerializer.parse(
        json["mode"],
        decodePath(path, "mode")
      ),
      postgres:
        json["postgres"] != null
          ? decodeList(
              json["postgres"],
              path,
              "postgres",
              (item: any, p: string, i: number) =>
                FlinkPostgresDtoSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      savepoints:
        json["savepoints"] != null
          ? FlinkSavepointPolicyDtoSerializer.parse(
              json["savepoints"],
              decodePath(path, "savepoints")
            )
          : json["savepoints"],
      sqlGateway:
        json["sql_gateway"] != null
          ? decodeBoolean(json["sql_gateway"], path, "sql_gateway")
          : json["sql_gateway"],
      taskManager: FlinkTaskManagerDtoSerializer.parse(
        json["task_manager"],
        decodePath(path, "task_manager")
      ),
    };
  },

  serialize(value: FlinkDeploymentSpecDto): any {
    return {
      ...extraProperties(value, [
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
      autoscaler:
        value.autoscaler != null
          ? FlinkAutoscalerDtoSerializer.serialize(value.autoscaler)
          : value.autoscaler,
      flink_version: value.flinkVersion,
      iceberg_catalogs:
        value.icebergCatalogs != null
          ? value.icebergCatalogs.map((item: any) =>
              FlinkIcebergCatalogDtoSerializer.serialize(item)
            )
          : undefined,
      image: value.image,
      job: value.job != null ? FlinkJobDtoSerializer.serialize(value.job) : value.job,
      job_manager: FlinkResourcesDtoSerializer.serialize(value.jobManager),
      kafka_clients:
        value.kafkaClients != null
          ? value.kafkaClients.map((item: any) =>
              FlinkKafkaClientDtoSerializer.serialize(item)
            )
          : undefined,
      mode: FlinkDeploymentModeDtoSerializer.serialize(value.mode),
      postgres:
        value.postgres != null
          ? value.postgres.map((item: any) => FlinkPostgresDtoSerializer.serialize(item))
          : undefined,
      savepoints:
        value.savepoints != null
          ? FlinkSavepointPolicyDtoSerializer.serialize(value.savepoints)
          : value.savepoints,
      sql_gateway: value.sqlGateway,
      task_manager: FlinkTaskManagerDtoSerializer.serialize(value.taskManager),
    };
  },
};
