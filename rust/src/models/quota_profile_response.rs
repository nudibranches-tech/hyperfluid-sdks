// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct QuotaProfileResponse {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    pub id: uuid::Uuid,

    pub max_api_calls_daily: i64,

    pub max_api_keys: i32,

    pub max_data_docks: i32,

    /// GPUs the org may hold at once, across every workload kind (#3708).
    pub max_gpus: i32,

    pub max_harbors: i32,

    pub max_kafka_services: i32,

    /// Inference requests per minute allowed through the LLM gateway
    /// (ADR-0039). `-1` = unlimited, in which case the platform's
    /// `InferencePolicy` defaults apply instead.
    pub max_llm_rpm: i32,

    pub max_llm_tokens_monthly: i64,

    /// Inference tokens per minute, same contract as `max_llm_rpm`.
    pub max_llm_tpm: i64,

    pub max_model_servings: i32,

    pub max_nextflow_environments: i32,

    pub max_pipeline_runs_monthly: i32,

    pub max_pipelines: i32,

    pub max_ram_gb: i32,

    pub max_service_accounts: i32,

    pub max_storage_gb: i32,

    pub max_users: i32,

    pub max_vcpu: i32,

    pub name: String,

    pub slug: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl QuotaProfileResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        id: uuid::Uuid,
        max_api_calls_daily: i64,
        max_api_keys: i32,
        max_data_docks: i32,
        max_gpus: i32,
        max_harbors: i32,
        max_kafka_services: i32,
        max_llm_rpm: i32,
        max_llm_tokens_monthly: i64,
        max_llm_tpm: i64,
        max_model_servings: i32,
        max_nextflow_environments: i32,
        max_pipeline_runs_monthly: i32,
        max_pipelines: i32,
        max_ram_gb: i32,
        max_service_accounts: i32,
        max_storage_gb: i32,
        max_users: i32,
        max_vcpu: i32,
        name: impl Into<String>,
        slug: impl Into<String>,
    ) -> Self {
        Self {
            description: None,
            id,
            max_api_calls_daily,
            max_api_keys,
            max_data_docks,
            max_gpus,
            max_harbors,
            max_kafka_services,
            max_llm_rpm,
            max_llm_tokens_monthly,
            max_llm_tpm,
            max_model_servings,
            max_nextflow_environments,
            max_pipeline_runs_monthly,
            max_pipelines,
            max_ram_gb,
            max_service_accounts,
            max_storage_gb,
            max_users,
            max_vcpu,
            name: name.into(),
            slug: slug.into(),
            extra: serde_json::Map::new(),
        }
    }
}
