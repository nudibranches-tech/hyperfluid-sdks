// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ArgocdOpenRecordKind {
    Pause,
    RevisionOverride,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ArgocdOpenRecordKind {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Pause => "pause",
            Self::RevisionOverride => "revision_override",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ArgocdOpenRecordKind {
    fn from(value: &str) -> Self {
        match value {
            "pause" => Self::Pause,
            "revision_override" => Self::RevisionOverride,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ArgocdOpenRecordKind {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ArgocdOpenRecordKind {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ArgocdOpenRecordKind {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ArgocdOpenRecordKind {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ArgocdOpenRecordKind {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ArgocdOpenRecordKind {
    fn encode(&self) -> String {
        self.to_string()
    }
}
