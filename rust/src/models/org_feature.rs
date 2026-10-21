// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// The per-org sellable feature entitlements.
///
/// Every variant maps 1:1 onto a [`ConsoleConfigFeatureFlag`] variant — the
/// deployment-wide Helm flag stays the kill switch and the org entitlement
/// decides within it (`effective = global AND org`). Deployment-posture flags
/// (`ShowMarketing`, `ShowDemoBanner`, `VaubanPreview`) deliberately have no
/// counterpart here: they are unauthenticated-bootstrap state, not
/// entitlements.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum OrgFeature {
    AirflowEnabled,
    SapienceAgentEnabled,
    SapienceResourcesEnabled,
    OntologyEnabled,
    AlertingEnabled,
    ModelServingEnabled,
    CiFarmEnabled,
    KafkaEnabled,
    ScheduledQueriesEnabled,
    ComputeDocksEnabled,
    ModelCatalogEnabled,
    NextflowEnabled,
    VirtualMachinesEnabled,
    ContainerCommandOverrideEnabled,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl OrgFeature {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::AirflowEnabled => "airflow_enabled",
            Self::SapienceAgentEnabled => "sapience_agent_enabled",
            Self::SapienceResourcesEnabled => "sapience_resources_enabled",
            Self::OntologyEnabled => "ontology_enabled",
            Self::AlertingEnabled => "alerting_enabled",
            Self::ModelServingEnabled => "model_serving_enabled",
            Self::CiFarmEnabled => "ci_farm_enabled",
            Self::KafkaEnabled => "kafka_enabled",
            Self::ScheduledQueriesEnabled => "scheduled_queries_enabled",
            Self::ComputeDocksEnabled => "compute_docks_enabled",
            Self::ModelCatalogEnabled => "model_catalog_enabled",
            Self::NextflowEnabled => "nextflow_enabled",
            Self::VirtualMachinesEnabled => "virtual_machines_enabled",
            Self::ContainerCommandOverrideEnabled => "container_command_override_enabled",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for OrgFeature {
    fn from(value: &str) -> Self {
        match value {
            "airflow_enabled" => Self::AirflowEnabled,
            "sapience_agent_enabled" => Self::SapienceAgentEnabled,
            "sapience_resources_enabled" => Self::SapienceResourcesEnabled,
            "ontology_enabled" => Self::OntologyEnabled,
            "alerting_enabled" => Self::AlertingEnabled,
            "model_serving_enabled" => Self::ModelServingEnabled,
            "ci_farm_enabled" => Self::CiFarmEnabled,
            "kafka_enabled" => Self::KafkaEnabled,
            "scheduled_queries_enabled" => Self::ScheduledQueriesEnabled,
            "compute_docks_enabled" => Self::ComputeDocksEnabled,
            "model_catalog_enabled" => Self::ModelCatalogEnabled,
            "nextflow_enabled" => Self::NextflowEnabled,
            "virtual_machines_enabled" => Self::VirtualMachinesEnabled,
            "container_command_override_enabled" => Self::ContainerCommandOverrideEnabled,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl fmt::Display for OrgFeature {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for OrgFeature {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for OrgFeature {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for OrgFeature {
    fn encode(&self) -> String {
        self.to_string()
    }
}
