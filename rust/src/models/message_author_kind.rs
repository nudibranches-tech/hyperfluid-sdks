// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Which side of the boundary wrote a message. This — not a flag on the
/// request — is what the derived status transition reads.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum MessageAuthorKind {
    OrgUser,
    PlatformAdmin,
    System,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl MessageAuthorKind {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::OrgUser => "org_user",
            Self::PlatformAdmin => "platform_admin",
            Self::System => "system",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for MessageAuthorKind {
    fn from(value: &str) -> Self {
        match value {
            "org_user" => Self::OrgUser,
            "platform_admin" => Self::PlatformAdmin,
            "system" => Self::System,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for MessageAuthorKind {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for MessageAuthorKind {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for MessageAuthorKind {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for MessageAuthorKind {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for MessageAuthorKind {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for MessageAuthorKind {
    fn encode(&self) -> String {
        self.to_string()
    }
}
