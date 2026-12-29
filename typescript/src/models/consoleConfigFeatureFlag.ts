// this file is @generated
import { decodeString } from "../decode.js";

export const ConsoleConfigFeatureFlag = {
  ShowDemoBanner: "show_demo_banner",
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
  DecisionModelsEnabled: "decision_models_enabled",
  ObjectStorageEnabled: "object_storage_enabled",
  SqlEngineEnabled: "sql_engine_enabled",
  TinyQueryEnabled: "tiny_query_enabled",
  DashboardsEnabled: "dashboards_enabled",
  PipelinesEnabled: "pipelines_enabled",
  ContainerAppsEnabled: "container_apps_enabled",
  RegistryEnabled: "registry_enabled",
  ManagedPostgresqlEnabled: "managed_postgresql_enabled",
  KvCacheEnabled: "kv_cache_enabled",
  DevWorkstationsEnabled: "dev_workstations_enabled",
  SourceControlEnabled: "source_control_enabled",
  AiGatewayEnabled: "ai_gateway_enabled",
  RabbitmqEnabled: "rabbitmq_enabled",
  UserPoolsEnabled: "user_pools_enabled",
  RedTeamEnabled: "red_team_enabled",
  HelmConversionEnabled: "helm_conversion_enabled",
  SftpEnabled: "sftp_enabled",
  VirtualDesktopsEnabled: "virtual_desktops_enabled",
  TranscriptionModelsEnabled: "transcription_models_enabled",
  ArgocdEnabled: "argocd_enabled",
  StreamConnectEnabled: "stream_connect_enabled",
  FlinkEnabled: "flink_enabled",
  ShowSignupPage: "show_signup_page",
  YggdrasilEnabled: "yggdrasil_enabled",
  LlmAsyncEnabled: "llm_async_enabled",
  McpGatewayEnabled: "mcp_gateway_enabled",
} as const;
export type ConsoleConfigFeatureFlag =
  (typeof ConsoleConfigFeatureFlag)[keyof typeof ConsoleConfigFeatureFlag];

/** Converts `ConsoleConfigFeatureFlag` values from (`parse`) and to (`serialize`) their JSON form. */
export const ConsoleConfigFeatureFlagSerializer = {
  parse(json: any, path = "$"): ConsoleConfigFeatureFlag {
    return decodeString(json, path) as ConsoleConfigFeatureFlag;
  },

  serialize(value: ConsoleConfigFeatureFlag | (string & {})): any {
    return value;
  },
};
