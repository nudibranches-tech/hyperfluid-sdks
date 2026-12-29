// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum EgressItemStatusDto {
    Accepted,
    Proposed,
    Refused,
    Expired,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl EgressItemStatusDto {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Accepted => "accepted",
            Self::Proposed => "proposed",
            Self::Refused => "refused",
            Self::Expired => "expired",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for EgressItemStatusDto {
    fn from(value: &str) -> Self {
        match value {
            "accepted" => Self::Accepted,
            "proposed" => Self::Proposed,
            "refused" => Self::Refused,
            "expired" => Self::Expired,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for EgressItemStatusDto {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for EgressItemStatusDto {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for EgressItemStatusDto {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for EgressItemStatusDto {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for EgressItemStatusDto {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for EgressItemStatusDto {
    fn encode(&self) -> String {
        self.to_string()
    }
}
