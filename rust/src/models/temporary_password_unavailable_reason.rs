// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Why the caller cannot ask for a temporary password now.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum TemporaryPasswordUnavailableReason {
    IdentityLoginUnavailable,
    RuleForbids,
    Pooler,
    RoleConflict,
    Frozen,
    NotReady,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl TemporaryPasswordUnavailableReason {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::IdentityLoginUnavailable => "identity_login_unavailable",
            Self::RuleForbids => "rule_forbids",
            Self::Pooler => "pooler",
            Self::RoleConflict => "role_conflict",
            Self::Frozen => "frozen",
            Self::NotReady => "not_ready",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for TemporaryPasswordUnavailableReason {
    fn from(value: &str) -> Self {
        match value {
            "identity_login_unavailable" => Self::IdentityLoginUnavailable,
            "rule_forbids" => Self::RuleForbids,
            "pooler" => Self::Pooler,
            "role_conflict" => Self::RoleConflict,
            "frozen" => Self::Frozen,
            "not_ready" => Self::NotReady,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for TemporaryPasswordUnavailableReason {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for TemporaryPasswordUnavailableReason {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for TemporaryPasswordUnavailableReason {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for TemporaryPasswordUnavailableReason {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for TemporaryPasswordUnavailableReason {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for TemporaryPasswordUnavailableReason {
    fn encode(&self) -> String {
        self.to_string()
    }
}
