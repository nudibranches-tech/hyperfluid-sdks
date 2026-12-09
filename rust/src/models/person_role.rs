// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// A role a person holds on a product.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum PersonRole {
    OwnerTeam,
    TechnicalTeam,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl PersonRole {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::OwnerTeam => "owner_team",
            Self::TechnicalTeam => "technical_team",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for PersonRole {
    fn from(value: &str) -> Self {
        match value {
            "owner_team" => Self::OwnerTeam,
            "technical_team" => Self::TechnicalTeam,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for PersonRole {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for PersonRole {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for PersonRole {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for PersonRole {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for PersonRole {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for PersonRole {
    fn encode(&self) -> String {
        self.to_string()
    }
}
