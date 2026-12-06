// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// The kind of resource an investigation's evidence or fix points at.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum InvestigationResourceKind {
    ContainerApp,
    ManagedPostgresql,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl InvestigationResourceKind {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::ContainerApp => "container_app",
            Self::ManagedPostgresql => "managed_postgresql",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for InvestigationResourceKind {
    fn from(value: &str) -> Self {
        match value {
            "container_app" => Self::ContainerApp,
            "managed_postgresql" => Self::ManagedPostgresql,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for InvestigationResourceKind {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for InvestigationResourceKind {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for InvestigationResourceKind {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for InvestigationResourceKind {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for InvestigationResourceKind {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for InvestigationResourceKind {
    fn encode(&self) -> String {
        self.to_string()
    }
}
