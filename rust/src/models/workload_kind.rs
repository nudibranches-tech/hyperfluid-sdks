// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// What kind of workload a container belongs to, as the operator's inventory
/// classifies it (label-first, then ownerRef-chain — see
/// `hf_bin_operator::domain::workload_inventory::owner`, P2a). Serialized
/// verbatim (no `rename_all`) so the wire string is the bare Rust variant
/// name, matching `ServiceLinkKind`'s own convention — the overlapping
/// variants (`ContainerApp`, `Pipeline`, `Airflow`, `Trino`, `Kafka`,
/// `ManagedPostgreSQL`, `HfKeyValueCache`) must read identically in the
/// environment-map and the workload-security views for the same resource.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum WorkloadKind {
    ContainerApp,
    AppInstance,
    Pipeline,
    Airflow,
    ComputeDock,
    DevWorkstation,
    AiAgent,
    Agent,
    GithubRunner,
    ForgejoRunner,
    ModelServing,
    ManagedPostgreSql,
    HfKeyValueCache,
    HfRabbitMq,
    Kafka,
    Trino,
    Registry,
    Platform,
    Other,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl WorkloadKind {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::ContainerApp => "ContainerApp",
            Self::AppInstance => "AppInstance",
            Self::Pipeline => "Pipeline",
            Self::Airflow => "Airflow",
            Self::ComputeDock => "ComputeDock",
            Self::DevWorkstation => "DevWorkstation",
            Self::AiAgent => "AiAgent",
            Self::Agent => "Agent",
            Self::GithubRunner => "GithubRunner",
            Self::ForgejoRunner => "ForgejoRunner",
            Self::ModelServing => "ModelServing",
            Self::ManagedPostgreSql => "ManagedPostgreSQL",
            Self::HfKeyValueCache => "HfKeyValueCache",
            Self::HfRabbitMq => "HfRabbitMq",
            Self::Kafka => "Kafka",
            Self::Trino => "Trino",
            Self::Registry => "Registry",
            Self::Platform => "Platform",
            Self::Other => "Other",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for WorkloadKind {
    fn from(value: &str) -> Self {
        match value {
            "ContainerApp" => Self::ContainerApp,
            "AppInstance" => Self::AppInstance,
            "Pipeline" => Self::Pipeline,
            "Airflow" => Self::Airflow,
            "ComputeDock" => Self::ComputeDock,
            "DevWorkstation" => Self::DevWorkstation,
            "AiAgent" => Self::AiAgent,
            "Agent" => Self::Agent,
            "GithubRunner" => Self::GithubRunner,
            "ForgejoRunner" => Self::ForgejoRunner,
            "ModelServing" => Self::ModelServing,
            "ManagedPostgreSQL" => Self::ManagedPostgreSql,
            "HfKeyValueCache" => Self::HfKeyValueCache,
            "HfRabbitMq" => Self::HfRabbitMq,
            "Kafka" => Self::Kafka,
            "Trino" => Self::Trino,
            "Registry" => Self::Registry,
            "Platform" => Self::Platform,
            "Other" => Self::Other,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for WorkloadKind {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for WorkloadKind {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for WorkloadKind {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for WorkloadKind {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for WorkloadKind {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for WorkloadKind {
    fn encode(&self) -> String {
        self.to_string()
    }
}
