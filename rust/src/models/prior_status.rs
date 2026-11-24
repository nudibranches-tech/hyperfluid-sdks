// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum PriorStatus {
    New,
    PriorConfirmedSameSource,
    PriorConfirmedChangedSource,
    PriorNeedsValidation,
    PriorDeferred,
    PriorBlocked,
    PriorOutOfScope,
    PriorCoveredSameSource,
    PriorCoveredChangedSource,
    PriorRejectedClaimChanged,
    None,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl PriorStatus {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::New => "new",
            Self::PriorConfirmedSameSource => "prior_confirmed_same_source",
            Self::PriorConfirmedChangedSource => "prior_confirmed_changed_source",
            Self::PriorNeedsValidation => "prior_needs_validation",
            Self::PriorDeferred => "prior_deferred",
            Self::PriorBlocked => "prior_blocked",
            Self::PriorOutOfScope => "prior_out_of_scope",
            Self::PriorCoveredSameSource => "prior_covered_same_source",
            Self::PriorCoveredChangedSource => "prior_covered_changed_source",
            Self::PriorRejectedClaimChanged => "prior_rejected_claim_changed",
            Self::None => "none",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for PriorStatus {
    fn from(value: &str) -> Self {
        match value {
            "new" => Self::New,
            "prior_confirmed_same_source" => Self::PriorConfirmedSameSource,
            "prior_confirmed_changed_source" => Self::PriorConfirmedChangedSource,
            "prior_needs_validation" => Self::PriorNeedsValidation,
            "prior_deferred" => Self::PriorDeferred,
            "prior_blocked" => Self::PriorBlocked,
            "prior_out_of_scope" => Self::PriorOutOfScope,
            "prior_covered_same_source" => Self::PriorCoveredSameSource,
            "prior_covered_changed_source" => Self::PriorCoveredChangedSource,
            "prior_rejected_claim_changed" => Self::PriorRejectedClaimChanged,
            "none" => Self::None,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for PriorStatus {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for PriorStatus {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for PriorStatus {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for PriorStatus {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for PriorStatus {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for PriorStatus {
    fn encode(&self) -> String {
        self.to_string()
    }
}
