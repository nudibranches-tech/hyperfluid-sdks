// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ArgocdGeneratorKind {
    ApplicationSet,
    AppOfApps,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ArgocdGeneratorKind {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::ApplicationSet => "application_set",
            Self::AppOfApps => "app_of_apps",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ArgocdGeneratorKind {
    fn from(value: &str) -> Self {
        match value {
            "application_set" => Self::ApplicationSet,
            "app_of_apps" => Self::AppOfApps,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ArgocdGeneratorKind {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ArgocdGeneratorKind {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ArgocdGeneratorKind {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ArgocdGeneratorKind {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ArgocdGeneratorKind {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ArgocdGeneratorKind {
    fn encode(&self) -> String {
        self.to_string()
    }
}
