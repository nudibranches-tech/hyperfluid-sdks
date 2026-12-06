// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum RunOutcome {
    Found,
    Inconclusive,
    Stopped,
    OutOfCredits,
    SpendCeiling,
    ModelNotAllowed,
    PolicyDisabled,
    PermissionRevoked,
    Interrupted,
    Failed,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl RunOutcome {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Found => "found",
            Self::Inconclusive => "inconclusive",
            Self::Stopped => "stopped",
            Self::OutOfCredits => "out_of_credits",
            Self::SpendCeiling => "spend_ceiling",
            Self::ModelNotAllowed => "model_not_allowed",
            Self::PolicyDisabled => "policy_disabled",
            Self::PermissionRevoked => "permission_revoked",
            Self::Interrupted => "interrupted",
            Self::Failed => "failed",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for RunOutcome {
    fn from(value: &str) -> Self {
        match value {
            "found" => Self::Found,
            "inconclusive" => Self::Inconclusive,
            "stopped" => Self::Stopped,
            "out_of_credits" => Self::OutOfCredits,
            "spend_ceiling" => Self::SpendCeiling,
            "model_not_allowed" => Self::ModelNotAllowed,
            "policy_disabled" => Self::PolicyDisabled,
            "permission_revoked" => Self::PermissionRevoked,
            "interrupted" => Self::Interrupted,
            "failed" => Self::Failed,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for RunOutcome {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for RunOutcome {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for RunOutcome {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for RunOutcome {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for RunOutcome {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for RunOutcome {
    fn encode(&self) -> String {
        self.to_string()
    }
}
