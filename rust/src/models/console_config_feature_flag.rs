// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ConsoleConfigFeatureFlag {
    ShowDemoBanner,
    AirflowEnabled,
    ShowMarketing,
    SapienceAgentEnabled,
    SapienceResourcesEnabled,
    OntologyEnabled,
    AlertingEnabled,
    ModelServingEnabled,
    CiFarmEnabled,
    KafkaEnabled,
    ScheduledQueriesEnabled,
    ComputeDocksEnabled,
    NextflowEnabled,
    ModelCatalogEnabled,
    VirtualMachinesEnabled,
    DecisionModelsEnabled,
    ObjectStorageEnabled,
    SqlEngineEnabled,
    TinyQueryEnabled,
    DashboardsEnabled,
    PipelinesEnabled,
    ContainerAppsEnabled,
    RegistryEnabled,
    ManagedPostgresqlEnabled,
    KvCacheEnabled,
    DevWorkstationsEnabled,
    SourceControlEnabled,
    AiGatewayEnabled,
    RabbitmqEnabled,
    UserPoolsEnabled,
    RedTeamEnabled,
    HelmConversionEnabled,
    SftpEnabled,
    VirtualDesktopsEnabled,
    TranscriptionModelsEnabled,
    ArgocdEnabled,
    StreamConnectEnabled,
    FlinkEnabled,
    ShowSignupPage,
    YggdrasilEnabled,
    LlmAsyncEnabled,
    McpGatewayEnabled,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ConsoleConfigFeatureFlag {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::ShowDemoBanner => "show_demo_banner",
            Self::AirflowEnabled => "airflow_enabled",
            Self::ShowMarketing => "show_marketing",
            Self::SapienceAgentEnabled => "sapience_agent_enabled",
            Self::SapienceResourcesEnabled => "sapience_resources_enabled",
            Self::OntologyEnabled => "ontology_enabled",
            Self::AlertingEnabled => "alerting_enabled",
            Self::ModelServingEnabled => "model_serving_enabled",
            Self::CiFarmEnabled => "ci_farm_enabled",
            Self::KafkaEnabled => "kafka_enabled",
            Self::ScheduledQueriesEnabled => "scheduled_queries_enabled",
            Self::ComputeDocksEnabled => "compute_docks_enabled",
            Self::NextflowEnabled => "nextflow_enabled",
            Self::ModelCatalogEnabled => "model_catalog_enabled",
            Self::VirtualMachinesEnabled => "virtual_machines_enabled",
            Self::DecisionModelsEnabled => "decision_models_enabled",
            Self::ObjectStorageEnabled => "object_storage_enabled",
            Self::SqlEngineEnabled => "sql_engine_enabled",
            Self::TinyQueryEnabled => "tiny_query_enabled",
            Self::DashboardsEnabled => "dashboards_enabled",
            Self::PipelinesEnabled => "pipelines_enabled",
            Self::ContainerAppsEnabled => "container_apps_enabled",
            Self::RegistryEnabled => "registry_enabled",
            Self::ManagedPostgresqlEnabled => "managed_postgresql_enabled",
            Self::KvCacheEnabled => "kv_cache_enabled",
            Self::DevWorkstationsEnabled => "dev_workstations_enabled",
            Self::SourceControlEnabled => "source_control_enabled",
            Self::AiGatewayEnabled => "ai_gateway_enabled",
            Self::RabbitmqEnabled => "rabbitmq_enabled",
            Self::UserPoolsEnabled => "user_pools_enabled",
            Self::RedTeamEnabled => "red_team_enabled",
            Self::HelmConversionEnabled => "helm_conversion_enabled",
            Self::SftpEnabled => "sftp_enabled",
            Self::VirtualDesktopsEnabled => "virtual_desktops_enabled",
            Self::TranscriptionModelsEnabled => "transcription_models_enabled",
            Self::ArgocdEnabled => "argocd_enabled",
            Self::StreamConnectEnabled => "stream_connect_enabled",
            Self::FlinkEnabled => "flink_enabled",
            Self::ShowSignupPage => "show_signup_page",
            Self::YggdrasilEnabled => "yggdrasil_enabled",
            Self::LlmAsyncEnabled => "llm_async_enabled",
            Self::McpGatewayEnabled => "mcp_gateway_enabled",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ConsoleConfigFeatureFlag {
    fn from(value: &str) -> Self {
        match value {
            "show_demo_banner" => Self::ShowDemoBanner,
            "airflow_enabled" => Self::AirflowEnabled,
            "show_marketing" => Self::ShowMarketing,
            "sapience_agent_enabled" => Self::SapienceAgentEnabled,
            "sapience_resources_enabled" => Self::SapienceResourcesEnabled,
            "ontology_enabled" => Self::OntologyEnabled,
            "alerting_enabled" => Self::AlertingEnabled,
            "model_serving_enabled" => Self::ModelServingEnabled,
            "ci_farm_enabled" => Self::CiFarmEnabled,
            "kafka_enabled" => Self::KafkaEnabled,
            "scheduled_queries_enabled" => Self::ScheduledQueriesEnabled,
            "compute_docks_enabled" => Self::ComputeDocksEnabled,
            "nextflow_enabled" => Self::NextflowEnabled,
            "model_catalog_enabled" => Self::ModelCatalogEnabled,
            "virtual_machines_enabled" => Self::VirtualMachinesEnabled,
            "decision_models_enabled" => Self::DecisionModelsEnabled,
            "object_storage_enabled" => Self::ObjectStorageEnabled,
            "sql_engine_enabled" => Self::SqlEngineEnabled,
            "tiny_query_enabled" => Self::TinyQueryEnabled,
            "dashboards_enabled" => Self::DashboardsEnabled,
            "pipelines_enabled" => Self::PipelinesEnabled,
            "container_apps_enabled" => Self::ContainerAppsEnabled,
            "registry_enabled" => Self::RegistryEnabled,
            "managed_postgresql_enabled" => Self::ManagedPostgresqlEnabled,
            "kv_cache_enabled" => Self::KvCacheEnabled,
            "dev_workstations_enabled" => Self::DevWorkstationsEnabled,
            "source_control_enabled" => Self::SourceControlEnabled,
            "ai_gateway_enabled" => Self::AiGatewayEnabled,
            "rabbitmq_enabled" => Self::RabbitmqEnabled,
            "user_pools_enabled" => Self::UserPoolsEnabled,
            "red_team_enabled" => Self::RedTeamEnabled,
            "helm_conversion_enabled" => Self::HelmConversionEnabled,
            "sftp_enabled" => Self::SftpEnabled,
            "virtual_desktops_enabled" => Self::VirtualDesktopsEnabled,
            "transcription_models_enabled" => Self::TranscriptionModelsEnabled,
            "argocd_enabled" => Self::ArgocdEnabled,
            "stream_connect_enabled" => Self::StreamConnectEnabled,
            "flink_enabled" => Self::FlinkEnabled,
            "show_signup_page" => Self::ShowSignupPage,
            "yggdrasil_enabled" => Self::YggdrasilEnabled,
            "llm_async_enabled" => Self::LlmAsyncEnabled,
            "mcp_gateway_enabled" => Self::McpGatewayEnabled,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ConsoleConfigFeatureFlag {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ConsoleConfigFeatureFlag {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ConsoleConfigFeatureFlag {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ConsoleConfigFeatureFlag {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ConsoleConfigFeatureFlag {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ConsoleConfigFeatureFlag {
    fn encode(&self) -> String {
        self.to_string()
    }
}
