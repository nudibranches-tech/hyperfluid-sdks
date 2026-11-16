// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Whether the bot answers in unencrypted rooms.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum MatrixUnencryptedRoomsDto {
    Never,
    Allowlisted,
    Any,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl MatrixUnencryptedRoomsDto {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Never => "never",
            Self::Allowlisted => "allowlisted",
            Self::Any => "any",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for MatrixUnencryptedRoomsDto {
    fn from(value: &str) -> Self {
        match value {
            "never" => Self::Never,
            "allowlisted" => Self::Allowlisted,
            "any" => Self::Any,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for MatrixUnencryptedRoomsDto {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for MatrixUnencryptedRoomsDto {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for MatrixUnencryptedRoomsDto {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for MatrixUnencryptedRoomsDto {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for MatrixUnencryptedRoomsDto {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for MatrixUnencryptedRoomsDto {
    fn encode(&self) -> String {
        self.to_string()
    }
}
