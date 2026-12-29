// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum CustomLimitField {
    MaxHarbors,
    MaxDataDocks,
    MaxPipelines,
    MaxModelServings,
    MaxUsers,
    MaxApiKeys,
    MaxServiceAccounts,
    MaxKafkaServices,
    MaxKafkaClients,
    MaxStreamConnectors,
    MaxKafkaReplications,
    MaxFlinkDeployments,
    MaxKafkaGatewayPorts,
    MaxNextflowEnvironments,
    MaxStorageGb,
    MaxVcpu,
    MaxRamGb,
    MaxGpus,
    MaxPipelineRunsMonthly,
    MaxLlmTokensMonthly,
    MaxLlmTokensPerSlot,
    MaxLlmRpm,
    MaxLlmTpm,
    MaxApiCallsDaily,
    MaxRedTeamRunsMonthly,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl CustomLimitField {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::MaxHarbors => "max_harbors",
            Self::MaxDataDocks => "max_data_docks",
            Self::MaxPipelines => "max_pipelines",
            Self::MaxModelServings => "max_model_servings",
            Self::MaxUsers => "max_users",
            Self::MaxApiKeys => "max_api_keys",
            Self::MaxServiceAccounts => "max_service_accounts",
            Self::MaxKafkaServices => "max_kafka_services",
            Self::MaxKafkaClients => "max_kafka_clients",
            Self::MaxStreamConnectors => "max_stream_connectors",
            Self::MaxKafkaReplications => "max_kafka_replications",
            Self::MaxFlinkDeployments => "max_flink_deployments",
            Self::MaxKafkaGatewayPorts => "max_kafka_gateway_ports",
            Self::MaxNextflowEnvironments => "max_nextflow_environments",
            Self::MaxStorageGb => "max_storage_gb",
            Self::MaxVcpu => "max_vcpu",
            Self::MaxRamGb => "max_ram_gb",
            Self::MaxGpus => "max_gpus",
            Self::MaxPipelineRunsMonthly => "max_pipeline_runs_monthly",
            Self::MaxLlmTokensMonthly => "max_llm_tokens_monthly",
            Self::MaxLlmTokensPerSlot => "max_llm_tokens_per_slot",
            Self::MaxLlmRpm => "max_llm_rpm",
            Self::MaxLlmTpm => "max_llm_tpm",
            Self::MaxApiCallsDaily => "max_api_calls_daily",
            Self::MaxRedTeamRunsMonthly => "max_red_team_runs_monthly",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for CustomLimitField {
    fn from(value: &str) -> Self {
        match value {
            "max_harbors" => Self::MaxHarbors,
            "max_data_docks" => Self::MaxDataDocks,
            "max_pipelines" => Self::MaxPipelines,
            "max_model_servings" => Self::MaxModelServings,
            "max_users" => Self::MaxUsers,
            "max_api_keys" => Self::MaxApiKeys,
            "max_service_accounts" => Self::MaxServiceAccounts,
            "max_kafka_services" => Self::MaxKafkaServices,
            "max_kafka_clients" => Self::MaxKafkaClients,
            "max_stream_connectors" => Self::MaxStreamConnectors,
            "max_kafka_replications" => Self::MaxKafkaReplications,
            "max_flink_deployments" => Self::MaxFlinkDeployments,
            "max_kafka_gateway_ports" => Self::MaxKafkaGatewayPorts,
            "max_nextflow_environments" => Self::MaxNextflowEnvironments,
            "max_storage_gb" => Self::MaxStorageGb,
            "max_vcpu" => Self::MaxVcpu,
            "max_ram_gb" => Self::MaxRamGb,
            "max_gpus" => Self::MaxGpus,
            "max_pipeline_runs_monthly" => Self::MaxPipelineRunsMonthly,
            "max_llm_tokens_monthly" => Self::MaxLlmTokensMonthly,
            "max_llm_tokens_per_slot" => Self::MaxLlmTokensPerSlot,
            "max_llm_rpm" => Self::MaxLlmRpm,
            "max_llm_tpm" => Self::MaxLlmTpm,
            "max_api_calls_daily" => Self::MaxApiCallsDaily,
            "max_red_team_runs_monthly" => Self::MaxRedTeamRunsMonthly,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for CustomLimitField {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for CustomLimitField {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for CustomLimitField {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for CustomLimitField {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for CustomLimitField {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for CustomLimitField {
    fn encode(&self) -> String {
        self.to_string()
    }
}
