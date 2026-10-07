// this file is @generated
import { extraProperties } from "../json.js";

export interface QuotaProfileResponse {
  description?: string | null | undefined;
  id: string;
  maxApiCallsDaily: number;
  maxApiKeys: number;
  maxDataDocks: number;
  /** GPUs the org may hold at once, across every workload kind (#3708). */
  maxGpus: number;
  maxHarbors: number;
  maxKafkaServices: number;
  /**
   * Inference requests per minute allowed through the LLM gateway
   * (ADR-0039). `-1` = unlimited, in which case the platform's
   * `InferencePolicy` defaults apply instead.
   */
  maxLlmRpm: number;
  maxLlmTokensMonthly: number;
  /** Inference tokens per minute, same contract as `max_llm_rpm`. */
  maxLlmTpm: number;
  maxModelServings: number;
  maxNextflowEnvironments: number;
  maxPipelineRunsMonthly: number;
  maxPipelines: number;
  maxRamGb: number;
  maxServiceAccounts: number;
  maxStorageGb: number;
  maxUsers: number;
  maxVcpu: number;
  name: string;
  slug: string;
}

/** Converts `QuotaProfileResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const QuotaProfileResponseSerializer = {
  parse(json: any): QuotaProfileResponse {
    return {
      ...extraProperties(json, [
        "description",
        "id",
        "max_api_calls_daily",
        "max_api_keys",
        "max_data_docks",
        "max_gpus",
        "max_harbors",
        "max_kafka_services",
        "max_llm_rpm",
        "max_llm_tokens_monthly",
        "max_llm_tpm",
        "max_model_servings",
        "max_nextflow_environments",
        "max_pipeline_runs_monthly",
        "max_pipelines",
        "max_ram_gb",
        "max_service_accounts",
        "max_storage_gb",
        "max_users",
        "max_vcpu",
        "name",
        "slug",
      ]),
      description: json["description"],
      id: json["id"],
      maxApiCallsDaily: json["max_api_calls_daily"],
      maxApiKeys: json["max_api_keys"],
      maxDataDocks: json["max_data_docks"],
      maxGpus: json["max_gpus"],
      maxHarbors: json["max_harbors"],
      maxKafkaServices: json["max_kafka_services"],
      maxLlmRpm: json["max_llm_rpm"],
      maxLlmTokensMonthly: json["max_llm_tokens_monthly"],
      maxLlmTpm: json["max_llm_tpm"],
      maxModelServings: json["max_model_servings"],
      maxNextflowEnvironments: json["max_nextflow_environments"],
      maxPipelineRunsMonthly: json["max_pipeline_runs_monthly"],
      maxPipelines: json["max_pipelines"],
      maxRamGb: json["max_ram_gb"],
      maxServiceAccounts: json["max_service_accounts"],
      maxStorageGb: json["max_storage_gb"],
      maxUsers: json["max_users"],
      maxVcpu: json["max_vcpu"],
      name: json["name"],
      slug: json["slug"],
    };
  },

  serialize(value: QuotaProfileResponse): any {
    return {
      ...extraProperties(value, [
        "description",
        "id",
        "maxApiCallsDaily",
        "maxApiKeys",
        "maxDataDocks",
        "maxGpus",
        "maxHarbors",
        "maxKafkaServices",
        "maxLlmRpm",
        "maxLlmTokensMonthly",
        "maxLlmTpm",
        "maxModelServings",
        "maxNextflowEnvironments",
        "maxPipelineRunsMonthly",
        "maxPipelines",
        "maxRamGb",
        "maxServiceAccounts",
        "maxStorageGb",
        "maxUsers",
        "maxVcpu",
        "name",
        "slug",
      ]),
      description: value.description,
      id: value.id,
      max_api_calls_daily: value.maxApiCallsDaily,
      max_api_keys: value.maxApiKeys,
      max_data_docks: value.maxDataDocks,
      max_gpus: value.maxGpus,
      max_harbors: value.maxHarbors,
      max_kafka_services: value.maxKafkaServices,
      max_llm_rpm: value.maxLlmRpm,
      max_llm_tokens_monthly: value.maxLlmTokensMonthly,
      max_llm_tpm: value.maxLlmTpm,
      max_model_servings: value.maxModelServings,
      max_nextflow_environments: value.maxNextflowEnvironments,
      max_pipeline_runs_monthly: value.maxPipelineRunsMonthly,
      max_pipelines: value.maxPipelines,
      max_ram_gb: value.maxRamGb,
      max_service_accounts: value.maxServiceAccounts,
      max_storage_gb: value.maxStorageGb,
      max_users: value.maxUsers,
      max_vcpu: value.maxVcpu,
      name: value.name,
      slug: value.slug,
    };
  },
};
