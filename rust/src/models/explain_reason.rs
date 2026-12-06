// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Why a decision came out as it did, as far as the caller may be told: the
/// layer of the policy that decided, never what it read.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ExplainReason {
    Allowed,
    NoGrant,
    ExplicitDeny,
    GuardrailBlocked,
    Unavailable,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ExplainReason {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Allowed => "allowed",
            Self::NoGrant => "no_grant",
            Self::ExplicitDeny => "explicit_deny",
            Self::GuardrailBlocked => "guardrail_blocked",
            Self::Unavailable => "unavailable",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ExplainReason {
    fn from(value: &str) -> Self {
        match value {
            "allowed" => Self::Allowed,
            "no_grant" => Self::NoGrant,
            "explicit_deny" => Self::ExplicitDeny,
            "guardrail_blocked" => Self::GuardrailBlocked,
            "unavailable" => Self::Unavailable,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ExplainReason {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ExplainReason {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ExplainReason {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ExplainReason {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ExplainReason {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ExplainReason {
    fn encode(&self) -> String {
        self.to_string()
    }
}
