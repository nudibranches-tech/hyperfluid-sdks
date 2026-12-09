// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Why an apply was sent back.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum BounceCode {
    CodeConflict,
    BuildFailed,
    ChecksFailed,
    ItemConflict,
    ApprovalsMoved,
    NotApplicable,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl BounceCode {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::CodeConflict => "code_conflict",
            Self::BuildFailed => "build_failed",
            Self::ChecksFailed => "checks_failed",
            Self::ItemConflict => "item_conflict",
            Self::ApprovalsMoved => "approvals_moved",
            Self::NotApplicable => "not_applicable",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for BounceCode {
    fn from(value: &str) -> Self {
        match value {
            "code_conflict" => Self::CodeConflict,
            "build_failed" => Self::BuildFailed,
            "checks_failed" => Self::ChecksFailed,
            "item_conflict" => Self::ItemConflict,
            "approvals_moved" => Self::ApprovalsMoved,
            "not_applicable" => Self::NotApplicable,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for BounceCode {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for BounceCode {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for BounceCode {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for BounceCode {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for BounceCode {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for BounceCode {
    fn encode(&self) -> String {
        self.to_string()
    }
}
