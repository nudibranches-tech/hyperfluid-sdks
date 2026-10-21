// this file is @generated
import { decodeString } from "../decode.js";

export const ConsoleConfigFeatureFlag = {
  ShowDemoBanner: "show_demo_banner",
  VaubanPreview: "vauban_preview",
  AirflowEnabled: "airflow_enabled",
  ShowMarketing: "show_marketing",
  SapienceAgentEnabled: "sapience_agent_enabled",
  SapienceResourcesEnabled: "sapience_resources_enabled",
  OntologyEnabled: "ontology_enabled",
  AlertingEnabled: "alerting_enabled",
  ModelServingEnabled: "model_serving_enabled",
  CiFarmEnabled: "ci_farm_enabled",
  KafkaEnabled: "kafka_enabled",
  ScheduledQueriesEnabled: "scheduled_queries_enabled",
  ComputeDocksEnabled: "compute_docks_enabled",
  NextflowEnabled: "nextflow_enabled",
  ModelCatalogEnabled: "model_catalog_enabled",
  VirtualMachinesEnabled: "virtual_machines_enabled",
  ContainerCommandOverrideEnabled: "container_command_override_enabled",
} as const;
export type ConsoleConfigFeatureFlag =
  | (typeof ConsoleConfigFeatureFlag)[keyof typeof ConsoleConfigFeatureFlag]
  | (string & {});

/** Converts `ConsoleConfigFeatureFlag` values from (`parse`) and to (`serialize`) their JSON form. */
export const ConsoleConfigFeatureFlagSerializer = {
  parse(json: any, path = "$"): ConsoleConfigFeatureFlag {
    return decodeString(json, path);
  },

  serialize(value: ConsoleConfigFeatureFlag): any {
    return value;
  },
};
