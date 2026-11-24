// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum RedTeamRunTrigger {
    Manual,
    Schedule,
    Retest,
    Api,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl RedTeamRunTrigger {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Manual => "manual",
            Self::Schedule => "schedule",
            Self::Retest => "retest",
            Self::Api => "api",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for RedTeamRunTrigger {
    fn from(value: &str) -> Self {
        match value {
            "manual" => Self::Manual,
            "schedule" => Self::Schedule,
            "retest" => Self::Retest,
            "api" => Self::Api,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for RedTeamRunTrigger {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for RedTeamRunTrigger {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for RedTeamRunTrigger {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for RedTeamRunTrigger {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for RedTeamRunTrigger {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for RedTeamRunTrigger {
    fn encode(&self) -> String {
        self.to_string()
    }
}
