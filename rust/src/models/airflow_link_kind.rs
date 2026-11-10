// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// The service kinds an environment may be granted egress to — exactly the
/// kinds the ServiceLink controller's `pod_selector_labels` can resolve into a
/// pod selector + port (`Pipeline` is deliberately absent: nothing connects
/// *to* a pipeline). Serialised PascalCase like `ServiceLinkKind` so the
/// operator maps 1:1.
///
/// `Trino` is the door a managed Trino connection needs. It is not the
/// governed-SQL path from DAG code — that one goes through Bifrost and is part
/// of the task-egress baseline, which is why this kind used to be absent —
/// but a connection that hands `TrinoHook` a coordinator address needs the
/// coordinator reachable, and a connection implies its own link so the path
/// opens with the connection and closes when it is withdrawn.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum AirflowLinkKind {
    ManagedPostgreSql,
    ContainerApp,
    Kafka,
    HfKeyValueCache,
    Trino,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl AirflowLinkKind {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::ManagedPostgreSql => "ManagedPostgreSQL",
            Self::ContainerApp => "ContainerApp",
            Self::Kafka => "Kafka",
            Self::HfKeyValueCache => "HfKeyValueCache",
            Self::Trino => "Trino",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for AirflowLinkKind {
    fn from(value: &str) -> Self {
        match value {
            "ManagedPostgreSQL" => Self::ManagedPostgreSql,
            "ContainerApp" => Self::ContainerApp,
            "Kafka" => Self::Kafka,
            "HfKeyValueCache" => Self::HfKeyValueCache,
            "Trino" => Self::Trino,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for AirflowLinkKind {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for AirflowLinkKind {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for AirflowLinkKind {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for AirflowLinkKind {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for AirflowLinkKind {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for AirflowLinkKind {
    fn encode(&self) -> String {
        self.to_string()
    }
}
