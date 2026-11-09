// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum TestImagePullFailureReason {
    Auth,
    NotFound,
    TagNotFound,
    Network,
    Protocol,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl TestImagePullFailureReason {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Auth => "AUTH",
            Self::NotFound => "NOT_FOUND",
            Self::TagNotFound => "TAG_NOT_FOUND",
            Self::Network => "NETWORK",
            Self::Protocol => "PROTOCOL",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for TestImagePullFailureReason {
    fn from(value: &str) -> Self {
        match value {
            "AUTH" => Self::Auth,
            "NOT_FOUND" => Self::NotFound,
            "TAG_NOT_FOUND" => Self::TagNotFound,
            "NETWORK" => Self::Network,
            "PROTOCOL" => Self::Protocol,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for TestImagePullFailureReason {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for TestImagePullFailureReason {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for TestImagePullFailureReason {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for TestImagePullFailureReason {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for TestImagePullFailureReason {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for TestImagePullFailureReason {
    fn encode(&self) -> String {
        self.to_string()
    }
}
