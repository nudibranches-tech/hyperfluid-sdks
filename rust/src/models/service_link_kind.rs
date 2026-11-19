// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// The kind of a service participating in a link. Constrained to the kinds the
/// ServiceLink controller knows how to resolve into a pod selector + port.
///
/// Object storage (shared Ceph/RGW) and the Hyperfluid platform control plane
/// are deliberately NOT link kinds: both are effectively always-reachable
/// (object storage is internet-exposed; the platform is a hard runtime
/// dependency), so their egress lives unconditionally in every workload's
/// baseline policy rather than being declared per-link (ADR-0021 §6–§7).
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ServiceLinkKind {
    Airflow,
    ContainerApp,
    HfKeyValueCache,
    HfRabbitMq,
    ManagedPostgreSql,
    Trino,
    Kafka,
    Pipeline,
    HfVirtualMachine,
    DevWorkstation,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ServiceLinkKind {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Airflow => "Airflow",
            Self::ContainerApp => "ContainerApp",
            Self::HfKeyValueCache => "HfKeyValueCache",
            Self::HfRabbitMq => "HfRabbitMq",
            Self::ManagedPostgreSql => "ManagedPostgreSQL",
            Self::Trino => "Trino",
            Self::Kafka => "Kafka",
            Self::Pipeline => "Pipeline",
            Self::HfVirtualMachine => "HfVirtualMachine",
            Self::DevWorkstation => "DevWorkstation",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ServiceLinkKind {
    fn from(value: &str) -> Self {
        match value {
            "Airflow" => Self::Airflow,
            "ContainerApp" => Self::ContainerApp,
            "HfKeyValueCache" => Self::HfKeyValueCache,
            "HfRabbitMq" => Self::HfRabbitMq,
            "ManagedPostgreSQL" => Self::ManagedPostgreSql,
            "Trino" => Self::Trino,
            "Kafka" => Self::Kafka,
            "Pipeline" => Self::Pipeline,
            "HfVirtualMachine" => Self::HfVirtualMachine,
            "DevWorkstation" => Self::DevWorkstation,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ServiceLinkKind {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ServiceLinkKind {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ServiceLinkKind {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ServiceLinkKind {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ServiceLinkKind {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ServiceLinkKind {
    fn encode(&self) -> String {
        self.to_string()
    }
}
