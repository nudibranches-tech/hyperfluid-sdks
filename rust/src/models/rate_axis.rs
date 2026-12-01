// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// One of the two rate axes of a key: requests per minute or tokens per
/// minute. A request for a higher limit names exactly one.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum RateAxis {
    Rpm,
    Tpm,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl RateAxis {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Rpm => "rpm",
            Self::Tpm => "tpm",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for RateAxis {
    fn from(value: &str) -> Self {
        match value {
            "rpm" => Self::Rpm,
            "tpm" => Self::Tpm,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for RateAxis {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for RateAxis {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for RateAxis {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for RateAxis {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for RateAxis {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for RateAxis {
    fn encode(&self) -> String {
        self.to_string()
    }
}
