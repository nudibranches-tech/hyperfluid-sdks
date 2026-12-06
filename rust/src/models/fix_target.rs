// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// A closed list of screens a fix can point at; a fix never carries a command.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum FixTarget {
    AppEnvironment,
    AppWorkload,
    AppDeploys,
    DatabaseOverview,
    DatabaseMetrics,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl FixTarget {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::AppEnvironment => "app_environment",
            Self::AppWorkload => "app_workload",
            Self::AppDeploys => "app_deploys",
            Self::DatabaseOverview => "database_overview",
            Self::DatabaseMetrics => "database_metrics",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for FixTarget {
    fn from(value: &str) -> Self {
        match value {
            "app_environment" => Self::AppEnvironment,
            "app_workload" => Self::AppWorkload,
            "app_deploys" => Self::AppDeploys,
            "database_overview" => Self::DatabaseOverview,
            "database_metrics" => Self::DatabaseMetrics,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for FixTarget {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for FixTarget {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for FixTarget {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for FixTarget {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for FixTarget {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for FixTarget {
    fn encode(&self) -> String {
        self.to_string()
    }
}
