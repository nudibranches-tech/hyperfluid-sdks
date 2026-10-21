// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ConsoleConfigFeatureFlag {
    ShowDemoBanner,
    VaubanPreview,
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
    ContainerCommandOverrideEnabled,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ConsoleConfigFeatureFlag {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::ShowDemoBanner => "show_demo_banner",
            Self::VaubanPreview => "vauban_preview",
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
            Self::ContainerCommandOverrideEnabled => "container_command_override_enabled",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ConsoleConfigFeatureFlag {
    fn from(value: &str) -> Self {
        match value {
            "show_demo_banner" => Self::ShowDemoBanner,
            "vauban_preview" => Self::VaubanPreview,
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
            "container_command_override_enabled" => Self::ContainerCommandOverrideEnabled,
            other => Self::Unknown(other.to_owned()),
        }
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
