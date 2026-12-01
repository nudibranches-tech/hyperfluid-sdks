// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum RequestState {
    Pending,
    PartiallyApproved,
    Escalated,
    Approved,
    Applied,
    ApplyFailed,
    Closed,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl RequestState {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Pending => "pending",
            Self::PartiallyApproved => "partially_approved",
            Self::Escalated => "escalated",
            Self::Approved => "approved",
            Self::Applied => "applied",
            Self::ApplyFailed => "apply_failed",
            Self::Closed => "closed",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for RequestState {
    fn from(value: &str) -> Self {
        match value {
            "pending" => Self::Pending,
            "partially_approved" => Self::PartiallyApproved,
            "escalated" => Self::Escalated,
            "approved" => Self::Approved,
            "applied" => Self::Applied,
            "apply_failed" => Self::ApplyFailed,
            "closed" => Self::Closed,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for RequestState {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for RequestState {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for RequestState {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for RequestState {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for RequestState {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for RequestState {
    fn encode(&self) -> String {
        self.to_string()
    }
}
