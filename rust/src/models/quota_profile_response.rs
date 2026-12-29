// this file is @generated
use super::storage_limits::StorageLimits;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct QuotaProfileResponse {
    pub description: Option<String>,

    pub id: uuid::Uuid,

    /// The plan organizations created without one are placed on.
    pub is_default: bool,

    /// Service class given to an org a model's policy does not list
    /// (`reserved` | `high` | `standard` | `best_effort`).
    pub llm_default_class: Option<String>,

    /// Whether the org may use off-peak-only keys and earn the discount.
    pub llm_offpeak_eligible: Option<bool>,

    pub max_api_calls_daily: i64,

    pub max_api_keys: i32,

    pub max_data_docks: i32,

    pub max_flink_deployments: i32,

    /// GPUs the org may hold at once, across every workload kind.
    pub max_gpus: i32,

    pub max_harbors: i32,

    pub max_kafka_clients: i32,

    pub max_kafka_gateway_ports: i32,

    pub max_kafka_replications: i32,

    pub max_kafka_services: i32,

    /// Inference requests per minute allowed through the LLM gateway. `-1` = unlimited, in which case the platform's
    /// `InferencePolicy` defaults apply instead.
    pub max_llm_rpm: i32,

    pub max_llm_tokens_monthly: i64,

    /// Counted tokens per 2h slot. `-1` = unlimited. Optional in the
    /// schema so a client generated from this spec still reads a console that
    /// predates the field.
    pub max_llm_tokens_per_slot: Option<i64>,

    /// Inference tokens per minute, same contract as `max_llm_rpm`.
    pub max_llm_tpm: i64,

    pub max_model_servings: i32,

    pub max_nextflow_environments: i32,

    pub max_pipeline_runs_monthly: i32,

    pub max_pipelines: i32,

    pub max_ram_gb: i32,

    pub max_red_team_runs_monthly: i32,

    pub max_service_accounts: i32,

    pub max_storage_gb: i32,

    pub max_stream_connectors: i32,

    pub max_users: i32,

    pub max_vcpu: i32,

    pub max_virtual_machines: i32,

    pub name: String,

    pub slug: String,

    pub storage_limits: Option<StorageLimits>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl QuotaProfileResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        id: uuid::Uuid,
        is_default: bool,
        max_api_calls_daily: i64,
        max_api_keys: i32,
        max_data_docks: i32,
        max_flink_deployments: i32,
        max_gpus: i32,
        max_harbors: i32,
        max_kafka_clients: i32,
        max_kafka_gateway_ports: i32,
        max_kafka_replications: i32,
        max_kafka_services: i32,
        max_llm_rpm: i32,
        max_llm_tokens_monthly: i64,
        max_llm_tpm: i64,
        max_model_servings: i32,
        max_nextflow_environments: i32,
        max_pipeline_runs_monthly: i32,
        max_pipelines: i32,
        max_ram_gb: i32,
        max_red_team_runs_monthly: i32,
        max_service_accounts: i32,
        max_storage_gb: i32,
        max_stream_connectors: i32,
        max_users: i32,
        max_vcpu: i32,
        max_virtual_machines: i32,
        name: impl Into<String>,
        slug: impl Into<String>,
    ) -> Self {
        Self {
            description: None,
            id,
            is_default,
            llm_default_class: None,
            llm_offpeak_eligible: None,
            max_api_calls_daily,
            max_api_keys,
            max_data_docks,
            max_flink_deployments,
            max_gpus,
            max_harbors,
            max_kafka_clients,
            max_kafka_gateway_ports,
            max_kafka_replications,
            max_kafka_services,
            max_llm_rpm,
            max_llm_tokens_monthly,
            max_llm_tokens_per_slot: None,
            max_llm_tpm,
            max_model_servings,
            max_nextflow_environments,
            max_pipeline_runs_monthly,
            max_pipelines,
            max_ram_gb,
            max_red_team_runs_monthly,
            max_service_accounts,
            max_storage_gb,
            max_stream_connectors,
            max_users,
            max_vcpu,
            max_virtual_machines,
            name: name.into(),
            slug: slug.into(),
            storage_limits: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for QuotaProfileResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("description")?;
        let field_1 = fields.required("id")?;
        let field_2 = fields.required("is_default")?;
        let field_3 = fields.optional("llm_default_class")?;
        let field_4 = fields.optional("llm_offpeak_eligible")?;
        let field_5 = fields.required("max_api_calls_daily")?;
        let field_6 = fields.required("max_api_keys")?;
        let field_7 = fields.required("max_data_docks")?;
        let field_8 = fields.required("max_flink_deployments")?;
        let field_9 = fields.required("max_gpus")?;
        let field_10 = fields.required("max_harbors")?;
        let field_11 = fields.required("max_kafka_clients")?;
        let field_12 = fields.required("max_kafka_gateway_ports")?;
        let field_13 = fields.required("max_kafka_replications")?;
        let field_14 = fields.required("max_kafka_services")?;
        let field_15 = fields.required("max_llm_rpm")?;
        let field_16 = fields.required("max_llm_tokens_monthly")?;
        let field_17 = fields.optional("max_llm_tokens_per_slot")?;
        let field_18 = fields.required("max_llm_tpm")?;
        let field_19 = fields.required("max_model_servings")?;
        let field_20 = fields.required("max_nextflow_environments")?;
        let field_21 = fields.required("max_pipeline_runs_monthly")?;
        let field_22 = fields.required("max_pipelines")?;
        let field_23 = fields.required("max_ram_gb")?;
        let field_24 = fields.required("max_red_team_runs_monthly")?;
        let field_25 = fields.required("max_service_accounts")?;
        let field_26 = fields.required("max_storage_gb")?;
        let field_27 = fields.required("max_stream_connectors")?;
        let field_28 = fields.required("max_users")?;
        let field_29 = fields.required("max_vcpu")?;
        let field_30 = fields.required("max_virtual_machines")?;
        let field_31 = fields.required("name")?;
        let field_32 = fields.required("slug")?;
        let field_33 = fields.optional("storage_limits")?;
        let rest = fields.rest()?;
        Ok(Self {
            description: field_0,
            id: field_1,
            is_default: field_2,
            llm_default_class: field_3,
            llm_offpeak_eligible: field_4,
            max_api_calls_daily: field_5,
            max_api_keys: field_6,
            max_data_docks: field_7,
            max_flink_deployments: field_8,
            max_gpus: field_9,
            max_harbors: field_10,
            max_kafka_clients: field_11,
            max_kafka_gateway_ports: field_12,
            max_kafka_replications: field_13,
            max_kafka_services: field_14,
            max_llm_rpm: field_15,
            max_llm_tokens_monthly: field_16,
            max_llm_tokens_per_slot: field_17,
            max_llm_tpm: field_18,
            max_model_servings: field_19,
            max_nextflow_environments: field_20,
            max_pipeline_runs_monthly: field_21,
            max_pipelines: field_22,
            max_ram_gb: field_23,
            max_red_team_runs_monthly: field_24,
            max_service_accounts: field_25,
            max_storage_gb: field_26,
            max_stream_connectors: field_27,
            max_users: field_28,
            max_vcpu: field_29,
            max_virtual_machines: field_30,
            name: field_31,
            slug: field_32,
            storage_limits: field_33,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for QuotaProfileResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "description", &self.description)?;
        out.put("id", &self.id)?;
        out.put("is_default", &self.is_default)?;
        crate::models::codec::put_some(out, "llm_default_class", &self.llm_default_class)?;
        crate::models::codec::put_some(out, "llm_offpeak_eligible", &self.llm_offpeak_eligible)?;
        out.put("max_api_calls_daily", &self.max_api_calls_daily)?;
        out.put("max_api_keys", &self.max_api_keys)?;
        out.put("max_data_docks", &self.max_data_docks)?;
        out.put("max_flink_deployments", &self.max_flink_deployments)?;
        out.put("max_gpus", &self.max_gpus)?;
        out.put("max_harbors", &self.max_harbors)?;
        out.put("max_kafka_clients", &self.max_kafka_clients)?;
        out.put("max_kafka_gateway_ports", &self.max_kafka_gateway_ports)?;
        out.put("max_kafka_replications", &self.max_kafka_replications)?;
        out.put("max_kafka_services", &self.max_kafka_services)?;
        out.put("max_llm_rpm", &self.max_llm_rpm)?;
        out.put("max_llm_tokens_monthly", &self.max_llm_tokens_monthly)?;
        crate::models::codec::put_some(
            out,
            "max_llm_tokens_per_slot",
            &self.max_llm_tokens_per_slot,
        )?;
        out.put("max_llm_tpm", &self.max_llm_tpm)?;
        out.put("max_model_servings", &self.max_model_servings)?;
        out.put("max_nextflow_environments", &self.max_nextflow_environments)?;
        out.put("max_pipeline_runs_monthly", &self.max_pipeline_runs_monthly)?;
        out.put("max_pipelines", &self.max_pipelines)?;
        out.put("max_ram_gb", &self.max_ram_gb)?;
        out.put("max_red_team_runs_monthly", &self.max_red_team_runs_monthly)?;
        out.put("max_service_accounts", &self.max_service_accounts)?;
        out.put("max_storage_gb", &self.max_storage_gb)?;
        out.put("max_stream_connectors", &self.max_stream_connectors)?;
        out.put("max_users", &self.max_users)?;
        out.put("max_vcpu", &self.max_vcpu)?;
        out.put("max_virtual_machines", &self.max_virtual_machines)?;
        out.put("name", &self.name)?;
        out.put("slug", &self.slug)?;
        crate::models::codec::put_some(out, "storage_limits", &self.storage_limits)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for QuotaProfileResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for QuotaProfileResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
