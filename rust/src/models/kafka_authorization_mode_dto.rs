// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// How clients are authorized on the cluster. `grants` is one-way: a cluster never goes back to
/// `legacy` (409 `KAFKA_AUTHORIZATION_DOWNGRADE`).
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum KafkaAuthorizationModeDto {
    Legacy,
    Grants,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl KafkaAuthorizationModeDto {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Legacy => "legacy",
            Self::Grants => "grants",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for KafkaAuthorizationModeDto {
    fn from(value: &str) -> Self {
        match value {
            "legacy" => Self::Legacy,
            "grants" => Self::Grants,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for KafkaAuthorizationModeDto {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for KafkaAuthorizationModeDto {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for KafkaAuthorizationModeDto {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for KafkaAuthorizationModeDto {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for KafkaAuthorizationModeDto {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for KafkaAuthorizationModeDto {
    fn encode(&self) -> String {
        self.to_string()
    }
}
