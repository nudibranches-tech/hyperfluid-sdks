// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Principal kinds the gateway attributes usage to.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum AiUsagePrincipalType {
    ApiKey,
    ServiceAccount,
    User,
    Peer,
    Unknown,
    /// A value this version of the SDK does not know yet.
    Other(String),
}

impl AiUsagePrincipalType {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::ApiKey => "api_key",
            Self::ServiceAccount => "service_account",
            Self::User => "user",
            Self::Peer => "peer",
            Self::Unknown => "unknown",
            Self::Other(value) => value,
        }
    }
}

impl From<&str> for AiUsagePrincipalType {
    fn from(value: &str) -> Self {
        match value {
            "api_key" => Self::ApiKey,
            "service_account" => Self::ServiceAccount,
            "user" => Self::User,
            "peer" => Self::Peer,
            "unknown" => Self::Unknown,
            other => Self::Other(other.to_owned()),
        }
    }
}

impl From<String> for AiUsagePrincipalType {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for AiUsagePrincipalType {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for AiUsagePrincipalType {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for AiUsagePrincipalType {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for AiUsagePrincipalType {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for AiUsagePrincipalType {
    fn encode(&self) -> String {
        self.to_string()
    }
}
