// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// The closed tool set. The two terminal tools end a turn.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ToolName {
    SearchLogs,
    GetMetrics,
    GetAppStatus,
    ListDeploys,
    GetDatabaseStatus,
    MapEnvironment,
    SubmitFindings,
    SubmitInconclusive,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ToolName {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::SearchLogs => "search_logs",
            Self::GetMetrics => "get_metrics",
            Self::GetAppStatus => "get_app_status",
            Self::ListDeploys => "list_deploys",
            Self::GetDatabaseStatus => "get_database_status",
            Self::MapEnvironment => "map_environment",
            Self::SubmitFindings => "submit_findings",
            Self::SubmitInconclusive => "submit_inconclusive",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ToolName {
    fn from(value: &str) -> Self {
        match value {
            "search_logs" => Self::SearchLogs,
            "get_metrics" => Self::GetMetrics,
            "get_app_status" => Self::GetAppStatus,
            "list_deploys" => Self::ListDeploys,
            "get_database_status" => Self::GetDatabaseStatus,
            "map_environment" => Self::MapEnvironment,
            "submit_findings" => Self::SubmitFindings,
            "submit_inconclusive" => Self::SubmitInconclusive,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ToolName {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ToolName {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ToolName {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ToolName {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ToolName {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ToolName {
    fn encode(&self) -> String {
        self.to_string()
    }
}
