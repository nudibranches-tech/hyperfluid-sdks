// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath } from "../decode.js";
import {
  type ResourceOverviewResponse,
  ResourceOverviewResponseSerializer,
} from "./resourceOverviewResponse.js";
/**
 * Per-service resource overview for an organization's home page.
 *
 * One indexed `COUNT(*)` (plus the distinct harbor slugs) per service in a
 * single query, plus a K8s list for model servings (no DB table), so the home
 * page loads its deployed-services grid in one request. Each card links into a
 * harbor that actually holds the resource (see [`ResourceOverviewResponse`]).
 */
export interface OrganizationOverviewResponse {
  aiAgents: ResourceOverviewResponse;
  appInstances: ResourceOverviewResponse;
  catalogs: ResourceOverviewResponse;
  containerApps: ResourceOverviewResponse;
  dashboards: ResourceOverviewResponse;
  databases: ResourceOverviewResponse;
  devWorkstations: ResourceOverviewResponse;
  keyValueCaches: ResourceOverviewResponse;
  messageQueues: ResourceOverviewResponse;
  modelServings: ResourceOverviewResponse;
  nextflow: ResourceOverviewResponse;
  pipelines: ResourceOverviewResponse;
  rabbitmqs: ResourceOverviewResponse;
  registryProjects: ResourceOverviewResponse;
  sqlClusters: ResourceOverviewResponse;
}

/** Converts `OrganizationOverviewResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const OrganizationOverviewResponseSerializer = {
  parse(json: any, path = "$"): OrganizationOverviewResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "ai_agents",
        "app_instances",
        "catalogs",
        "container_apps",
        "dashboards",
        "databases",
        "dev_workstations",
        "key_value_caches",
        "message_queues",
        "model_servings",
        "nextflow",
        "pipelines",
        "rabbitmqs",
        "registry_projects",
        "sql_clusters",
      ]),
      aiAgents: ResourceOverviewResponseSerializer.parse(
        json["ai_agents"],
        decodePath(path, "ai_agents")
      ),
      appInstances: ResourceOverviewResponseSerializer.parse(
        json["app_instances"],
        decodePath(path, "app_instances")
      ),
      catalogs: ResourceOverviewResponseSerializer.parse(
        json["catalogs"],
        decodePath(path, "catalogs")
      ),
      containerApps: ResourceOverviewResponseSerializer.parse(
        json["container_apps"],
        decodePath(path, "container_apps")
      ),
      dashboards: ResourceOverviewResponseSerializer.parse(
        json["dashboards"],
        decodePath(path, "dashboards")
      ),
      databases: ResourceOverviewResponseSerializer.parse(
        json["databases"],
        decodePath(path, "databases")
      ),
      devWorkstations: ResourceOverviewResponseSerializer.parse(
        json["dev_workstations"],
        decodePath(path, "dev_workstations")
      ),
      keyValueCaches: ResourceOverviewResponseSerializer.parse(
        json["key_value_caches"],
        decodePath(path, "key_value_caches")
      ),
      messageQueues: ResourceOverviewResponseSerializer.parse(
        json["message_queues"],
        decodePath(path, "message_queues")
      ),
      modelServings: ResourceOverviewResponseSerializer.parse(
        json["model_servings"],
        decodePath(path, "model_servings")
      ),
      nextflow: ResourceOverviewResponseSerializer.parse(
        json["nextflow"],
        decodePath(path, "nextflow")
      ),
      pipelines: ResourceOverviewResponseSerializer.parse(
        json["pipelines"],
        decodePath(path, "pipelines")
      ),
      rabbitmqs: ResourceOverviewResponseSerializer.parse(
        json["rabbitmqs"],
        decodePath(path, "rabbitmqs")
      ),
      registryProjects: ResourceOverviewResponseSerializer.parse(
        json["registry_projects"],
        decodePath(path, "registry_projects")
      ),
      sqlClusters: ResourceOverviewResponseSerializer.parse(
        json["sql_clusters"],
        decodePath(path, "sql_clusters")
      ),
    };
  },

  serialize(value: OrganizationOverviewResponse): any {
    return {
      ...extraProperties(value, [
        "aiAgents",
        "appInstances",
        "catalogs",
        "containerApps",
        "dashboards",
        "databases",
        "devWorkstations",
        "keyValueCaches",
        "messageQueues",
        "modelServings",
        "nextflow",
        "pipelines",
        "rabbitmqs",
        "registryProjects",
        "sqlClusters",
      ]),
      ai_agents: ResourceOverviewResponseSerializer.serialize(value.aiAgents),
      app_instances: ResourceOverviewResponseSerializer.serialize(value.appInstances),
      catalogs: ResourceOverviewResponseSerializer.serialize(value.catalogs),
      container_apps: ResourceOverviewResponseSerializer.serialize(value.containerApps),
      dashboards: ResourceOverviewResponseSerializer.serialize(value.dashboards),
      databases: ResourceOverviewResponseSerializer.serialize(value.databases),
      dev_workstations: ResourceOverviewResponseSerializer.serialize(
        value.devWorkstations
      ),
      key_value_caches: ResourceOverviewResponseSerializer.serialize(
        value.keyValueCaches
      ),
      message_queues: ResourceOverviewResponseSerializer.serialize(value.messageQueues),
      model_servings: ResourceOverviewResponseSerializer.serialize(value.modelServings),
      nextflow: ResourceOverviewResponseSerializer.serialize(value.nextflow),
      pipelines: ResourceOverviewResponseSerializer.serialize(value.pipelines),
      rabbitmqs: ResourceOverviewResponseSerializer.serialize(value.rabbitmqs),
      registry_projects: ResourceOverviewResponseSerializer.serialize(
        value.registryProjects
      ),
      sql_clusters: ResourceOverviewResponseSerializer.serialize(value.sqlClusters),
    };
  },
};
