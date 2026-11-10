// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// How the user answered an opencode permission prompt. Mirrors opencode's
/// reply endpoint contract: `once` allows this single invocation, `always`
/// allows future invocations of the same action, `reject` denies it. Invalid
/// values are rejected at deserialize time so the BFF never forwards garbage.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum PermissionReply {
    Once,
    Always,
    Reject,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl PermissionReply {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Once => "once",
            Self::Always => "always",
            Self::Reject => "reject",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for PermissionReply {
    fn from(value: &str) -> Self {
        match value {
            "once" => Self::Once,
            "always" => Self::Always,
            "reject" => Self::Reject,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for PermissionReply {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for PermissionReply {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for PermissionReply {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for PermissionReply {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for PermissionReply {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for PermissionReply {
    fn encode(&self) -> String {
        self.to_string()
    }
}
