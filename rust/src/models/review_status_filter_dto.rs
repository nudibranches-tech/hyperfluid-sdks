// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ReviewStatusFilterDto {
    Proposed,
    Refused,
    Escalated,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ReviewStatusFilterDto {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Proposed => "proposed",
            Self::Refused => "refused",
            Self::Escalated => "escalated",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ReviewStatusFilterDto {
    fn from(value: &str) -> Self {
        match value {
            "proposed" => Self::Proposed,
            "refused" => Self::Refused,
            "escalated" => Self::Escalated,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ReviewStatusFilterDto {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ReviewStatusFilterDto {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ReviewStatusFilterDto {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ReviewStatusFilterDto {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ReviewStatusFilterDto {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ReviewStatusFilterDto {
    fn encode(&self) -> String {
        self.to_string()
    }
}
