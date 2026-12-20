// this file is @generated
import { decodeString } from "../decode.js";
/**
 * The per-org sellable feature entitlements.
 *
 * Every variant maps 1:1 onto a [`ConsoleConfigFeatureFlag`] variant — the
 * deployment-wide Helm flag stays the kill switch and the org entitlement
 * decides within it (`effective = global AND org`). Deployment-posture flags
 * (`ShowMarketing`, `ShowDemoBanner`) deliberately have no
 * counterpart here: they are unauthenticated-bootstrap state, not
 * entitlements.
 */
export const OrgFeature = {
  AirflowEnabled: "airflow_enabled",
  SapienceAgentEnabled: "sapience_agent_enabled",
  SapienceResourcesEnabled: "sapience_resources_enabled",
  OntologyEnabled: "ontology_enabled",
  AlertingEnabled: "alerting_enabled",
  ModelServingEnabled: "model_serving_enabled",
  CiFarmEnabled: "ci_farm_enabled",
  KafkaEnabled: "kafka_enabled",
  ScheduledQueriesEnabled: "scheduled_queries_enabled",
  ComputeDocksEnabled: "compute_docks_enabled",
  ModelCatalogEnabled: "model_catalog_enabled",
  NextflowEnabled: "nextflow_enabled",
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
  RedTeamEnabled: "red_team_enabled",
  HelmConversionEnabled: "helm_conversion_enabled",
  SftpEnabled: "sftp_enabled",
  VirtualDesktopsEnabled: "virtual_desktops_enabled",
  TranscriptionModelsEnabled: "transcription_models_enabled",
  ArgocdEnabled: "argocd_enabled",
  YggdrasilEnabled: "yggdrasil_enabled",
  UserPoolsEnabled: "user_pools_enabled",
  LlmAsyncEnabled: "llm_async_enabled",
} as const;
export type OrgFeature = (typeof OrgFeature)[keyof typeof OrgFeature];

/** Converts `OrgFeature` values from (`parse`) and to (`serialize`) their JSON form. */
export const OrgFeatureSerializer = {
  parse(json: any, path = "$"): OrgFeature {
    return decodeString(json, path) as OrgFeature;
  },

  serialize(value: OrgFeature | (string & {})): any {
    return value;
  },
};
