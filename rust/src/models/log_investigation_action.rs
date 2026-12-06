// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// What happened to the run.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum LogInvestigationAction {
    Created,
    Stopped,
    Finished,
    Deleted,
    Purged,
    ModelCall,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl LogInvestigationAction {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Created => "created",
            Self::Stopped => "stopped",
            Self::Finished => "finished",
            Self::Deleted => "deleted",
            Self::Purged => "purged",
            Self::ModelCall => "model_call",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for LogInvestigationAction {
    fn from(value: &str) -> Self {
        match value {
            "created" => Self::Created,
            "stopped" => Self::Stopped,
            "finished" => Self::Finished,
            "deleted" => Self::Deleted,
            "purged" => Self::Purged,
            "model_call" => Self::ModelCall,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for LogInvestigationAction {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for LogInvestigationAction {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for LogInvestigationAction {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for LogInvestigationAction {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for LogInvestigationAction {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for LogInvestigationAction {
    fn encode(&self) -> String {
        self.to_string()
    }
}
