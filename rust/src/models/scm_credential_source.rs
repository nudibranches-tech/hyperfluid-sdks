// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ScmCredentialSource {
    Secret,
    Minted,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ScmCredentialSource {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Secret => "secret",
            Self::Minted => "minted",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ScmCredentialSource {
    fn from(value: &str) -> Self {
        match value {
            "secret" => Self::Secret,
            "minted" => Self::Minted,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ScmCredentialSource {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ScmCredentialSource {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ScmCredentialSource {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ScmCredentialSource {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ScmCredentialSource {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ScmCredentialSource {
    fn encode(&self) -> String {
        self.to_string()
    }
}
