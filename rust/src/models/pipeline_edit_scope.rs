// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// What an edit can change on a pipeline.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum PipelineEditScope {
    Full,
    ScheduleOnly,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl PipelineEditScope {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Full => "full",
            Self::ScheduleOnly => "schedule_only",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for PipelineEditScope {
    fn from(value: &str) -> Self {
        match value {
            "full" => Self::Full,
            "schedule_only" => Self::ScheduleOnly,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for PipelineEditScope {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for PipelineEditScope {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for PipelineEditScope {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for PipelineEditScope {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for PipelineEditScope {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for PipelineEditScope {
    fn encode(&self) -> String {
        self.to_string()
    }
}
