// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// The two kinds of pod of a Flink deployment, for narrowing its logs.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum FlinkComponent {
    Jobmanager,
    Taskmanager,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl FlinkComponent {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Jobmanager => "jobmanager",
            Self::Taskmanager => "taskmanager",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for FlinkComponent {
    fn from(value: &str) -> Self {
        match value {
            "jobmanager" => Self::Jobmanager,
            "taskmanager" => Self::Taskmanager,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for FlinkComponent {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for FlinkComponent {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for FlinkComponent {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for FlinkComponent {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for FlinkComponent {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for FlinkComponent {
    fn encode(&self) -> String {
        self.to_string()
    }
}
