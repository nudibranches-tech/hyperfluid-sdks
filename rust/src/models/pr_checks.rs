// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Rolled-up CI status for a PR, derived from GitHub's `statusCheckRollup`.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum PrChecks {
    None,
    Pending,
    Success,
    Failure,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl PrChecks {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::None => "none",
            Self::Pending => "pending",
            Self::Success => "success",
            Self::Failure => "failure",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for PrChecks {
    fn from(value: &str) -> Self {
        match value {
            "none" => Self::None,
            "pending" => Self::Pending,
            "success" => Self::Success,
            "failure" => Self::Failure,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for PrChecks {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for PrChecks {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for PrChecks {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for PrChecks {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for PrChecks {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for PrChecks {
    fn encode(&self) -> String {
        self.to_string()
    }
}
