// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// How the pipeline responds to email authentication failures (SPF/DKIM/DMARC).
/// Verdicts are always recorded in attachment metadata regardless of policy.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum EmailAuthPolicy {
    Permissive,
    RejectOnDmarcFail,
    RejectOnAnyAuthFail,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl EmailAuthPolicy {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Permissive => "permissive",
            Self::RejectOnDmarcFail => "reject_on_dmarc_fail",
            Self::RejectOnAnyAuthFail => "reject_on_any_auth_fail",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for EmailAuthPolicy {
    fn from(value: &str) -> Self {
        match value {
            "permissive" => Self::Permissive,
            "reject_on_dmarc_fail" => Self::RejectOnDmarcFail,
            "reject_on_any_auth_fail" => Self::RejectOnAnyAuthFail,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for EmailAuthPolicy {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for EmailAuthPolicy {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for EmailAuthPolicy {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for EmailAuthPolicy {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for EmailAuthPolicy {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for EmailAuthPolicy {
    fn encode(&self) -> String {
        self.to_string()
    }
}
