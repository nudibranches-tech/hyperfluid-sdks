// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Git hosting provider of an image source.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum GitProvider {
    Github,
    Gitlab,
    Forgejo,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl GitProvider {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Github => "github",
            Self::Gitlab => "gitlab",
            Self::Forgejo => "forgejo",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for GitProvider {
    fn from(value: &str) -> Self {
        match value {
            "github" => Self::Github,
            "gitlab" => Self::Gitlab,
            "forgejo" => Self::Forgejo,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for GitProvider {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for GitProvider {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for GitProvider {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for GitProvider {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for GitProvider {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for GitProvider {
    fn encode(&self) -> String {
        self.to_string()
    }
}
