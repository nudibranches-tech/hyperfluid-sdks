// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// What a member did to a tool server of their organization.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum McpServerAction {
    Enabled,
    Updated,
    Suspended,
    Resumed,
    Removed,
    CredentialSet,
    CredentialRemoved,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl McpServerAction {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Enabled => "enabled",
            Self::Updated => "updated",
            Self::Suspended => "suspended",
            Self::Resumed => "resumed",
            Self::Removed => "removed",
            Self::CredentialSet => "credential_set",
            Self::CredentialRemoved => "credential_removed",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for McpServerAction {
    fn from(value: &str) -> Self {
        match value {
            "enabled" => Self::Enabled,
            "updated" => Self::Updated,
            "suspended" => Self::Suspended,
            "resumed" => Self::Resumed,
            "removed" => Self::Removed,
            "credential_set" => Self::CredentialSet,
            "credential_removed" => Self::CredentialRemoved,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for McpServerAction {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for McpServerAction {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for McpServerAction {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for McpServerAction {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for McpServerAction {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for McpServerAction {
    fn encode(&self) -> String {
        self.to_string()
    }
}
