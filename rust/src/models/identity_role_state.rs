// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Where the caller's database role stands.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum IdentityRoleState {
    NotEnrolled,
    Pending,
    Ready,
    Conflict,
    Disabled,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl IdentityRoleState {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::NotEnrolled => "not_enrolled",
            Self::Pending => "pending",
            Self::Ready => "ready",
            Self::Conflict => "conflict",
            Self::Disabled => "disabled",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for IdentityRoleState {
    fn from(value: &str) -> Self {
        match value {
            "not_enrolled" => Self::NotEnrolled,
            "pending" => Self::Pending,
            "ready" => Self::Ready,
            "conflict" => Self::Conflict,
            "disabled" => Self::Disabled,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for IdentityRoleState {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for IdentityRoleState {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for IdentityRoleState {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for IdentityRoleState {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for IdentityRoleState {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for IdentityRoleState {
    fn encode(&self) -> String {
        self.to_string()
    }
}
