// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// What the check of a model came to.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ModelCheckStatus {
    Accepted,
    Refused,
    SecretMissing,
    NotReady,
    Unsupported,
    Unchecked,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ModelCheckStatus {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Accepted => "accepted",
            Self::Refused => "refused",
            Self::SecretMissing => "secret_missing",
            Self::NotReady => "not_ready",
            Self::Unsupported => "unsupported",
            Self::Unchecked => "unchecked",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ModelCheckStatus {
    fn from(value: &str) -> Self {
        match value {
            "accepted" => Self::Accepted,
            "refused" => Self::Refused,
            "secret_missing" => Self::SecretMissing,
            "not_ready" => Self::NotReady,
            "unsupported" => Self::Unsupported,
            "unchecked" => Self::Unchecked,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ModelCheckStatus {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ModelCheckStatus {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ModelCheckStatus {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ModelCheckStatus {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ModelCheckStatus {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ModelCheckStatus {
    fn encode(&self) -> String {
        self.to_string()
    }
}
