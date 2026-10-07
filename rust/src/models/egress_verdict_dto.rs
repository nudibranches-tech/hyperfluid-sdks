// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum EgressVerdictDto {
    Forwarded,
    Dropped,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl EgressVerdictDto {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Forwarded => "forwarded",
            Self::Dropped => "dropped",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for EgressVerdictDto {
    fn from(value: &str) -> Self {
        match value {
            "forwarded" => Self::Forwarded,
            "dropped" => Self::Dropped,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl fmt::Display for EgressVerdictDto {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for EgressVerdictDto {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for EgressVerdictDto {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for EgressVerdictDto {
    fn encode(&self) -> String {
        self.to_string()
    }
}
