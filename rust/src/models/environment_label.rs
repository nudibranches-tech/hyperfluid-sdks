// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// How an organization labelled an environment. The wire value is the TEXT
/// stored under the CHECK of `harbor_governance.classification`.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum EnvironmentLabel {
    Production,
    Staging,
    Development,
    Regulated,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl EnvironmentLabel {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Production => "production",
            Self::Staging => "staging",
            Self::Development => "development",
            Self::Regulated => "regulated",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for EnvironmentLabel {
    fn from(value: &str) -> Self {
        match value {
            "production" => Self::Production,
            "staging" => Self::Staging,
            "development" => Self::Development,
            "regulated" => Self::Regulated,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for EnvironmentLabel {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for EnvironmentLabel {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for EnvironmentLabel {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for EnvironmentLabel {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for EnvironmentLabel {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for EnvironmentLabel {
    fn encode(&self) -> String {
        self.to_string()
    }
}
