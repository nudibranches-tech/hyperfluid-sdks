// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// One part of the organization's storage the tenant may see the state of.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum StorageCheckKind {
    Organization,
    Storage,
    AccessPolicy,
    AccessTokens,
    S3Gateway,
    Encryption,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl StorageCheckKind {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Organization => "organization",
            Self::Storage => "storage",
            Self::AccessPolicy => "access_policy",
            Self::AccessTokens => "access_tokens",
            Self::S3Gateway => "s3_gateway",
            Self::Encryption => "encryption",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for StorageCheckKind {
    fn from(value: &str) -> Self {
        match value {
            "organization" => Self::Organization,
            "storage" => Self::Storage,
            "access_policy" => Self::AccessPolicy,
            "access_tokens" => Self::AccessTokens,
            "s3_gateway" => Self::S3Gateway,
            "encryption" => Self::Encryption,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for StorageCheckKind {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for StorageCheckKind {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for StorageCheckKind {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for StorageCheckKind {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for StorageCheckKind {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for StorageCheckKind {
    fn encode(&self) -> String {
        self.to_string()
    }
}
