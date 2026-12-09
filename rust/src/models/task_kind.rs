// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// What a Task is for.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum TaskKind {
    Implement,
    UpdateConsumer,
    Migrate,
    Infra,
    Review,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl TaskKind {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Implement => "implement",
            Self::UpdateConsumer => "update_consumer",
            Self::Migrate => "migrate",
            Self::Infra => "infra",
            Self::Review => "review",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for TaskKind {
    fn from(value: &str) -> Self {
        match value {
            "implement" => Self::Implement,
            "update_consumer" => Self::UpdateConsumer,
            "migrate" => Self::Migrate,
            "infra" => Self::Infra,
            "review" => Self::Review,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for TaskKind {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for TaskKind {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for TaskKind {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for TaskKind {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for TaskKind {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for TaskKind {
    fn encode(&self) -> String {
        self.to_string()
    }
}
