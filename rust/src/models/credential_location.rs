// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Where a credential a detail row describes actually lives — the three forms
/// `hf_lib_domain_pipeline::models::api_key::ApiKey` can take in the document.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum CredentialLocation {
    Secret,
    Env,
    Literal,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl CredentialLocation {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Secret => "secret",
            Self::Env => "env",
            Self::Literal => "literal",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for CredentialLocation {
    fn from(value: &str) -> Self {
        match value {
            "secret" => Self::Secret,
            "env" => Self::Env,
            "literal" => Self::Literal,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for CredentialLocation {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for CredentialLocation {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for CredentialLocation {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for CredentialLocation {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for CredentialLocation {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for CredentialLocation {
    fn encode(&self) -> String {
        self.to_string()
    }
}
