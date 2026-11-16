// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// What the console, or the pod, found out about the credential.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ScmCredentialState {
    Valid,
    ExpiringSoon,
    Expired,
    Rejected,
    InsufficientScope,
    Restricted,
    Unreachable,
    RateLimited,
    Missing,
    NotCheckable,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ScmCredentialState {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Valid => "valid",
            Self::ExpiringSoon => "expiring_soon",
            Self::Expired => "expired",
            Self::Rejected => "rejected",
            Self::InsufficientScope => "insufficient_scope",
            Self::Restricted => "restricted",
            Self::Unreachable => "unreachable",
            Self::RateLimited => "rate_limited",
            Self::Missing => "missing",
            Self::NotCheckable => "not_checkable",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ScmCredentialState {
    fn from(value: &str) -> Self {
        match value {
            "valid" => Self::Valid,
            "expiring_soon" => Self::ExpiringSoon,
            "expired" => Self::Expired,
            "rejected" => Self::Rejected,
            "insufficient_scope" => Self::InsufficientScope,
            "restricted" => Self::Restricted,
            "unreachable" => Self::Unreachable,
            "rate_limited" => Self::RateLimited,
            "missing" => Self::Missing,
            "not_checkable" => Self::NotCheckable,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ScmCredentialState {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ScmCredentialState {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ScmCredentialState {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ScmCredentialState {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ScmCredentialState {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ScmCredentialState {
    fn encode(&self) -> String {
        self.to_string()
    }
}
