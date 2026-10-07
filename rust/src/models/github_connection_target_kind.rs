// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Whether a discovered target is a GitHub organization or a user account.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum GithubConnectionTargetKind {
    Organization,
    User,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl GithubConnectionTargetKind {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Organization => "organization",
            Self::User => "user",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for GithubConnectionTargetKind {
    fn from(value: &str) -> Self {
        match value {
            "organization" => Self::Organization,
            "user" => Self::User,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl fmt::Display for GithubConnectionTargetKind {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for GithubConnectionTargetKind {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for GithubConnectionTargetKind {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for GithubConnectionTargetKind {
    fn encode(&self) -> String {
        self.to_string()
    }
}
