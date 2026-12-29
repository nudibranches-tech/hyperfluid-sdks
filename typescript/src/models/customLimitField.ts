// this file is @generated
import { decodeString } from "../decode.js";

export const CustomLimitField = {
  MaxHarbors: "max_harbors",
  MaxDataDocks: "max_data_docks",
  MaxPipelines: "max_pipelines",
  MaxModelServings: "max_model_servings",
  MaxUsers: "max_users",
  MaxApiKeys: "max_api_keys",
  MaxServiceAccounts: "max_service_accounts",
  MaxKafkaServices: "max_kafka_services",
  MaxKafkaClients: "max_kafka_clients",
  MaxStreamConnectors: "max_stream_connectors",
  MaxKafkaReplications: "max_kafka_replications",
  MaxFlinkDeployments: "max_flink_deployments",
  MaxKafkaGatewayPorts: "max_kafka_gateway_ports",
  MaxNextflowEnvironments: "max_nextflow_environments",
  MaxStorageGb: "max_storage_gb",
  MaxVcpu: "max_vcpu",
  MaxRamGb: "max_ram_gb",
  MaxGpus: "max_gpus",
  MaxPipelineRunsMonthly: "max_pipeline_runs_monthly",
  MaxLlmTokensMonthly: "max_llm_tokens_monthly",
  MaxLlmTokensPerSlot: "max_llm_tokens_per_slot",
  MaxLlmRpm: "max_llm_rpm",
  MaxLlmTpm: "max_llm_tpm",
  MaxApiCallsDaily: "max_api_calls_daily",
  MaxRedTeamRunsMonthly: "max_red_team_runs_monthly",
} as const;
export type CustomLimitField = (typeof CustomLimitField)[keyof typeof CustomLimitField];

/** Converts `CustomLimitField` values from (`parse`) and to (`serialize`) their JSON form. */
export const CustomLimitFieldSerializer = {
  parse(json: any, path = "$"): CustomLimitField {
    return decodeString(json, path) as CustomLimitField;
  },

  serialize(value: CustomLimitField | (string & {})): any {
    return value;
  },
};
