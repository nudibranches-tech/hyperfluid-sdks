// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum CodeVisibilityDto {
    Private,
    TeamView,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl CodeVisibilityDto {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Private => "private",
            Self::TeamView => "team_view",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for CodeVisibilityDto {
    fn from(value: &str) -> Self {
        match value {
            "private" => Self::Private,
            "team_view" => Self::TeamView,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for CodeVisibilityDto {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for CodeVisibilityDto {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for CodeVisibilityDto {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for CodeVisibilityDto {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for CodeVisibilityDto {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for CodeVisibilityDto {
    fn encode(&self) -> String {
        self.to_string()
    }
}
