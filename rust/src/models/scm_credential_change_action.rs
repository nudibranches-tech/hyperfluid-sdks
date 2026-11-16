// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// What was done to a workstation's git credential.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ScmCredentialChangeAction {
    Rotate,
    Replace,
    Refresh,
    Remint,
    Restart,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ScmCredentialChangeAction {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Rotate => "rotate",
            Self::Replace => "replace",
            Self::Refresh => "refresh",
            Self::Remint => "remint",
            Self::Restart => "restart",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ScmCredentialChangeAction {
    fn from(value: &str) -> Self {
        match value {
            "rotate" => Self::Rotate,
            "replace" => Self::Replace,
            "refresh" => Self::Refresh,
            "remint" => Self::Remint,
            "restart" => Self::Restart,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ScmCredentialChangeAction {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ScmCredentialChangeAction {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ScmCredentialChangeAction {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ScmCredentialChangeAction {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ScmCredentialChangeAction {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ScmCredentialChangeAction {
    fn encode(&self) -> String {
        self.to_string()
    }
}
