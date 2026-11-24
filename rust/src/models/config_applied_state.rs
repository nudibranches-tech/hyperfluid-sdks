// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Where a bucket's settings stand on its backend.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ConfigAppliedState {
    Applied,
    Pending,
    Refused,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ConfigAppliedState {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Applied => "applied",
            Self::Pending => "pending",
            Self::Refused => "refused",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ConfigAppliedState {
    fn from(value: &str) -> Self {
        match value {
            "applied" => Self::Applied,
            "pending" => Self::Pending,
            "refused" => Self::Refused,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ConfigAppliedState {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ConfigAppliedState {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ConfigAppliedState {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ConfigAppliedState {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ConfigAppliedState {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ConfigAppliedState {
    fn encode(&self) -> String {
        self.to_string()
    }
}
