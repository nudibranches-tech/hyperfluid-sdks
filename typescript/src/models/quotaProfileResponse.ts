// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type StorageLimits, StorageLimitsSerializer } from "./storageLimits.js";

export interface QuotaProfileResponse {
  description?: string | null | undefined;
  id: string;
  /** The plan organizations created without one are placed on. */
  isDefault: boolean;
  /**
   * Service class given to an org a model's policy does not list
   * (`reserved` | `high` | `standard` | `best_effort`).
   */
  llmDefaultClass?: string | undefined;
  /** Whether the org may use off-peak-only keys and earn the discount. */
  llmOffpeakEligible?: boolean | undefined;
  maxApiCallsDaily: number;
  maxApiKeys: number;
  maxDataDocks: number;
  maxFlinkDeployments: number;
  /** GPUs the org may hold at once, across every workload kind. */
  maxGpus: number;
  maxHarbors: number;
  maxKafkaClients: number;
  maxKafkaGatewayPorts: number;
  maxKafkaReplications: number;
  maxKafkaServices: number;
  /**
   * Inference requests per minute allowed through the LLM gateway. `-1` = unlimited, in which case the platform's
   * `InferencePolicy` defaults apply instead.
   */
  maxLlmRpm: number;
  maxLlmTokensMonthly: number;
  /**
   * Counted tokens per 2h slot. `-1` = unlimited. Optional in the
   * schema so a client generated from this spec still reads a console that
   * predates the field.
   */
  maxLlmTokensPerSlot?: number | undefined;
  /** Inference tokens per minute, same contract as `max_llm_rpm`. */
  maxLlmTpm: number;
  maxModelServings: number;
  maxNextflowEnvironments: number;
  maxPipelineRunsMonthly: number;
  maxPipelines: number;
  maxRamGb: number;
  maxRedTeamRunsMonthly: number;
  maxServiceAccounts: number;
  maxStorageGb: number;
  maxStreamConnectors: number;
  maxUsers: number;
  maxVcpu: number;
  maxVirtualMachines: number;
  name: string;
  slug: string;
  storageLimits?: StorageLimits | undefined;
}

/** Converts `QuotaProfileResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const QuotaProfileResponseSerializer = {
  parse(json: any, path = "$"): QuotaProfileResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "description",
        "id",
        "is_default",
        "llm_default_class",
        "llm_offpeak_eligible",
        "max_api_calls_daily",
        "max_api_keys",
        "max_data_docks",
        "max_flink_deployments",
        "max_gpus",
        "max_harbors",
        "max_kafka_clients",
        "max_kafka_gateway_ports",
        "max_kafka_replications",
        "max_kafka_services",
        "max_llm_rpm",
        "max_llm_tokens_monthly",
        "max_llm_tokens_per_slot",
        "max_llm_tpm",
        "max_model_servings",
        "max_nextflow_environments",
        "max_pipeline_runs_monthly",
        "max_pipelines",
        "max_ram_gb",
        "max_red_team_runs_monthly",
        "max_service_accounts",
        "max_storage_gb",
        "max_stream_connectors",
        "max_users",
        "max_vcpu",
        "max_virtual_machines",
        "name",
        "slug",
        "storage_limits",
      ]),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      id: decodeString(json["id"], path, "id"),
      isDefault: decodeBoolean(json["is_default"], path, "is_default"),
      llmDefaultClass:
        json["llm_default_class"] != null
          ? decodeString(json["llm_default_class"], path, "llm_default_class")
          : undefined,
      llmOffpeakEligible:
        json["llm_offpeak_eligible"] != null
          ? decodeBoolean(json["llm_offpeak_eligible"], path, "llm_offpeak_eligible")
          : undefined,
      maxApiCallsDaily: decodeInteger(
        json["max_api_calls_daily"],
        path,
        "max_api_calls_daily"
      ),
      maxApiKeys: decodeInteger(json["max_api_keys"], path, "max_api_keys"),
      maxDataDocks: decodeInteger(json["max_data_docks"], path, "max_data_docks"),
      maxFlinkDeployments: decodeInteger(
        json["max_flink_deployments"],
        path,
        "max_flink_deployments"
      ),
      maxGpus: decodeInteger(json["max_gpus"], path, "max_gpus"),
      maxHarbors: decodeInteger(json["max_harbors"], path, "max_harbors"),
      maxKafkaClients: decodeInteger(
        json["max_kafka_clients"],
        path,
        "max_kafka_clients"
      ),
      maxKafkaGatewayPorts: decodeInteger(
        json["max_kafka_gateway_ports"],
        path,
        "max_kafka_gateway_ports"
      ),
      maxKafkaReplications: decodeInteger(
        json["max_kafka_replications"],
        path,
        "max_kafka_replications"
      ),
      maxKafkaServices: decodeInteger(
        json["max_kafka_services"],
        path,
        "max_kafka_services"
      ),
      maxLlmRpm: decodeInteger(json["max_llm_rpm"], path, "max_llm_rpm"),
      maxLlmTokensMonthly: decodeInteger(
        json["max_llm_tokens_monthly"],
        path,
        "max_llm_tokens_monthly"
      ),
      maxLlmTokensPerSlot:
        json["max_llm_tokens_per_slot"] != null
          ? decodeInteger(
              json["max_llm_tokens_per_slot"],
              path,
              "max_llm_tokens_per_slot"
            )
          : undefined,
      maxLlmTpm: decodeInteger(json["max_llm_tpm"], path, "max_llm_tpm"),
      maxModelServings: decodeInteger(
        json["max_model_servings"],
        path,
        "max_model_servings"
      ),
      maxNextflowEnvironments: decodeInteger(
        json["max_nextflow_environments"],
        path,
        "max_nextflow_environments"
      ),
      maxPipelineRunsMonthly: decodeInteger(
        json["max_pipeline_runs_monthly"],
        path,
        "max_pipeline_runs_monthly"
      ),
      maxPipelines: decodeInteger(json["max_pipelines"], path, "max_pipelines"),
      maxRamGb: decodeInteger(json["max_ram_gb"], path, "max_ram_gb"),
      maxRedTeamRunsMonthly: decodeInteger(
        json["max_red_team_runs_monthly"],
        path,
        "max_red_team_runs_monthly"
      ),
      maxServiceAccounts: decodeInteger(
        json["max_service_accounts"],
        path,
        "max_service_accounts"
      ),
      maxStorageGb: decodeInteger(json["max_storage_gb"], path, "max_storage_gb"),
      maxStreamConnectors: decodeInteger(
        json["max_stream_connectors"],
        path,
        "max_stream_connectors"
      ),
      maxUsers: decodeInteger(json["max_users"], path, "max_users"),
      maxVcpu: decodeInteger(json["max_vcpu"], path, "max_vcpu"),
      maxVirtualMachines: decodeInteger(
        json["max_virtual_machines"],
        path,
        "max_virtual_machines"
      ),
      name: decodeString(json["name"], path, "name"),
      slug: decodeString(json["slug"], path, "slug"),
      storageLimits:
        json["storage_limits"] != null
          ? StorageLimitsSerializer.parse(
              json["storage_limits"],
              decodePath(path, "storage_limits")
            )
          : undefined,
    };
  },

  serialize(value: QuotaProfileResponse): any {
    return {
      ...extraProperties(value, [
        "description",
        "id",
        "isDefault",
        "llmDefaultClass",
        "llmOffpeakEligible",
        "maxApiCallsDaily",
        "maxApiKeys",
        "maxDataDocks",
        "maxFlinkDeployments",
        "maxGpus",
        "maxHarbors",
        "maxKafkaClients",
        "maxKafkaGatewayPorts",
        "maxKafkaReplications",
        "maxKafkaServices",
        "maxLlmRpm",
        "maxLlmTokensMonthly",
        "maxLlmTokensPerSlot",
        "maxLlmTpm",
        "maxModelServings",
        "maxNextflowEnvironments",
        "maxPipelineRunsMonthly",
        "maxPipelines",
        "maxRamGb",
        "maxRedTeamRunsMonthly",
        "maxServiceAccounts",
        "maxStorageGb",
        "maxStreamConnectors",
        "maxUsers",
        "maxVcpu",
        "maxVirtualMachines",
        "name",
        "slug",
        "storageLimits",
      ]),
      description: value.description,
      id: value.id,
      is_default: value.isDefault,
      llm_default_class: value.llmDefaultClass,
      llm_offpeak_eligible: value.llmOffpeakEligible,
      max_api_calls_daily: value.maxApiCallsDaily,
      max_api_keys: value.maxApiKeys,
      max_data_docks: value.maxDataDocks,
      max_flink_deployments: value.maxFlinkDeployments,
      max_gpus: value.maxGpus,
      max_harbors: value.maxHarbors,
      max_kafka_clients: value.maxKafkaClients,
      max_kafka_gateway_ports: value.maxKafkaGatewayPorts,
      max_kafka_replications: value.maxKafkaReplications,
      max_kafka_services: value.maxKafkaServices,
      max_llm_rpm: value.maxLlmRpm,
      max_llm_tokens_monthly: value.maxLlmTokensMonthly,
      max_llm_tokens_per_slot: value.maxLlmTokensPerSlot,
      max_llm_tpm: value.maxLlmTpm,
      max_model_servings: value.maxModelServings,
      max_nextflow_environments: value.maxNextflowEnvironments,
      max_pipeline_runs_monthly: value.maxPipelineRunsMonthly,
      max_pipelines: value.maxPipelines,
      max_ram_gb: value.maxRamGb,
      max_red_team_runs_monthly: value.maxRedTeamRunsMonthly,
      max_service_accounts: value.maxServiceAccounts,
      max_storage_gb: value.maxStorageGb,
      max_stream_connectors: value.maxStreamConnectors,
      max_users: value.maxUsers,
      max_vcpu: value.maxVcpu,
      max_virtual_machines: value.maxVirtualMachines,
      name: value.name,
      slug: value.slug,
      storage_limits:
        value.storageLimits != null
          ? StorageLimitsSerializer.serialize(value.storageLimits)
          : undefined,
    };
  },
};
