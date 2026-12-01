// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// What a platform component does for the environment (ADR-0080). Clients
/// decode it tolerantly: a later release may add a value.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum PlatformRole {
    Monitoring,
    HealthCheck,
    DatabaseOperator,
    KubernetesApi,
    HyperfluidCore,
    Dns,
    Other,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl PlatformRole {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Monitoring => "monitoring",
            Self::HealthCheck => "health_check",
            Self::DatabaseOperator => "database_operator",
            Self::KubernetesApi => "kubernetes_api",
            Self::HyperfluidCore => "hyperfluid_core",
            Self::Dns => "dns",
            Self::Other => "other",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for PlatformRole {
    fn from(value: &str) -> Self {
        match value {
            "monitoring" => Self::Monitoring,
            "health_check" => Self::HealthCheck,
            "database_operator" => Self::DatabaseOperator,
            "kubernetes_api" => Self::KubernetesApi,
            "hyperfluid_core" => Self::HyperfluidCore,
            "dns" => Self::Dns,
            "other" => Self::Other,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for PlatformRole {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for PlatformRole {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for PlatformRole {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for PlatformRole {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for PlatformRole {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for PlatformRole {
    fn encode(&self) -> String {
        self.to_string()
    }
}
