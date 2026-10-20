// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Why the dock's policy refuses a request.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum RefusalReason {
    Grant,
    ReadOnly,
    Exposure,
    Sensitivity,
    Labels,
    OfficeHours,
    Impersonation,
    Maintenance,
    AgentScope,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl RefusalReason {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Grant => "grant",
            Self::ReadOnly => "read_only",
            Self::Exposure => "exposure",
            Self::Sensitivity => "sensitivity",
            Self::Labels => "labels",
            Self::OfficeHours => "office_hours",
            Self::Impersonation => "impersonation",
            Self::Maintenance => "maintenance",
            Self::AgentScope => "agent_scope",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for RefusalReason {
    fn from(value: &str) -> Self {
        match value {
            "grant" => Self::Grant,
            "read_only" => Self::ReadOnly,
            "exposure" => Self::Exposure,
            "sensitivity" => Self::Sensitivity,
            "labels" => Self::Labels,
            "office_hours" => Self::OfficeHours,
            "impersonation" => Self::Impersonation,
            "maintenance" => Self::Maintenance,
            "agent_scope" => Self::AgentScope,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl fmt::Display for RefusalReason {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for RefusalReason {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for RefusalReason {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for RefusalReason {
    fn encode(&self) -> String {
        self.to_string()
    }
}
