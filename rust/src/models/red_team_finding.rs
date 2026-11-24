// this file is @generated
use serde::{Deserialize, Deserializer, Serialize, Serializer};

use super::{
    red_team_finding_confirmed_variant::RedTeamFindingConfirmedVariant,
    red_team_finding_needs_validation_variant::RedTeamFindingNeedsValidationVariant,
    red_team_finding_rejected_variant::RedTeamFindingRejectedVariant,
};
use crate::models::codec;

/// One record of `findings.json`, keyed by its `verdict`.
///
/// Variants are told apart by `verdict`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub enum RedTeamFinding {
    Confirmed(Box<RedTeamFindingConfirmedVariant>),
    NeedsValidation(RedTeamFindingNeedsValidationVariant),
    Rejected(RedTeamFindingRejectedVariant),
    /// A variant this version of the SDK does not know yet, as received.
    Unknown(serde_json::Value),
}

impl RedTeamFinding {
    /// The `verdict` value of this variant.
    #[must_use]
    pub fn tag(&self) -> Option<&str> {
        match self {
            Self::Confirmed(_) => Some("confirmed"),
            Self::NeedsValidation(_) => Some("needs_validation"),
            Self::Rejected(_) => Some("rejected"),
            Self::Unknown(value) => value.get("verdict")?.as_str(),
        }
    }
}

impl From<RedTeamFindingConfirmedVariant> for RedTeamFinding {
    fn from(value: RedTeamFindingConfirmedVariant) -> Self {
        Self::Confirmed(Box::new(value))
    }
}

impl From<RedTeamFindingNeedsValidationVariant> for RedTeamFinding {
    fn from(value: RedTeamFindingNeedsValidationVariant) -> Self {
        Self::NeedsValidation(value)
    }
}

impl From<RedTeamFindingRejectedVariant> for RedTeamFinding {
    fn from(value: RedTeamFindingRejectedVariant) -> Self {
        Self::Rejected(value)
    }
}

impl Serialize for RedTeamFinding {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        match self {
            Self::Confirmed(value) => {
                codec::internally_tagged(serializer, "verdict", "confirmed", value)
            }
            Self::NeedsValidation(value) => {
                codec::internally_tagged(serializer, "verdict", "needs_validation", value)
            }
            Self::Rejected(value) => {
                codec::internally_tagged(serializer, "verdict", "rejected", value)
            }
            Self::Unknown(value) => value.serialize(serializer),
        }
    }
}

impl<'de> Deserialize<'de> for RedTeamFinding {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        let (tag, value) = codec::split_tag(deserializer, "verdict")?;
        Ok(match tag.as_str() {
            "confirmed" => Self::Confirmed(codec::from_value(value)?),
            "needs_validation" => Self::NeedsValidation(codec::from_value(value)?),
            "rejected" => Self::Rejected(codec::from_value(value)?),
            _ => Self::Unknown(value),
        })
    }
}
