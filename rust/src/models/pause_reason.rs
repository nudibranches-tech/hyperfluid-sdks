// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum PauseReason {
    ModelBusy,
    CreditsUnavailable,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl PauseReason {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::ModelBusy => "model_busy",
            Self::CreditsUnavailable => "credits_unavailable",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for PauseReason {
    fn from(value: &str) -> Self {
        match value {
            "model_busy" => Self::ModelBusy,
            "credits_unavailable" => Self::CreditsUnavailable,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for PauseReason {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for PauseReason {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for PauseReason {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for PauseReason {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for PauseReason {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for PauseReason {
    fn encode(&self) -> String {
        self.to_string()
    }
}
