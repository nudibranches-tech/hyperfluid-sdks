// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Why a release carries no check for an Example, for the console to name and to point at what
/// to change.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum UnwrittenReason {
    NoData,
    NoModel,
    NoAnswer,
    Refused,
    NotInTime,
    Unreadable,
    Other,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl UnwrittenReason {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::NoData => "no_data",
            Self::NoModel => "no_model",
            Self::NoAnswer => "no_answer",
            Self::Refused => "refused",
            Self::NotInTime => "not_in_time",
            Self::Unreadable => "unreadable",
            Self::Other => "other",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for UnwrittenReason {
    fn from(value: &str) -> Self {
        match value {
            "no_data" => Self::NoData,
            "no_model" => Self::NoModel,
            "no_answer" => Self::NoAnswer,
            "refused" => Self::Refused,
            "not_in_time" => Self::NotInTime,
            "unreadable" => Self::Unreadable,
            "other" => Self::Other,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for UnwrittenReason {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for UnwrittenReason {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for UnwrittenReason {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for UnwrittenReason {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for UnwrittenReason {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for UnwrittenReason {
    fn encode(&self) -> String {
        self.to_string()
    }
}
