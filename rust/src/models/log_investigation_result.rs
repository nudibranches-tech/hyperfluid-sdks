// this file is @generated
use serde::{Deserialize, Deserializer, Serialize, Serializer};

use super::{
    log_investigation_result_found_variant::LogInvestigationResultFoundVariant,
    log_investigation_result_inconclusive_variant::LogInvestigationResultInconclusiveVariant,
};
use crate::models::codec;

/// How a turn ends. An invalid terminal call goes back to the model as a tool
/// error and costs a step.
///
/// Variants are told apart by `outcome`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub enum LogInvestigationResult {
    Found(LogInvestigationResultFoundVariant),
    Inconclusive(LogInvestigationResultInconclusiveVariant),
    /// A variant this version of the SDK does not know yet, as received.
    Unknown(serde_json::Value),
}

impl LogInvestigationResult {
    /// The `outcome` value of this variant.
    #[must_use]
    pub fn tag(&self) -> Option<&str> {
        match self {
            Self::Found(_) => Some("found"),
            Self::Inconclusive(_) => Some("inconclusive"),
            Self::Unknown(value) => value.get("outcome")?.as_str(),
        }
    }
}

impl From<LogInvestigationResultFoundVariant> for LogInvestigationResult {
    fn from(value: LogInvestigationResultFoundVariant) -> Self {
        Self::Found(value)
    }
}

impl From<LogInvestigationResultInconclusiveVariant> for LogInvestigationResult {
    fn from(value: LogInvestigationResultInconclusiveVariant) -> Self {
        Self::Inconclusive(value)
    }
}

impl Serialize for LogInvestigationResult {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        match self {
            Self::Found(value) => codec::internally_tagged(serializer, "outcome", "found", value),
            Self::Inconclusive(value) => {
                codec::internally_tagged(serializer, "outcome", "inconclusive", value)
            }
            Self::Unknown(value) => value.serialize(serializer),
        }
    }
}

impl<'de> Deserialize<'de> for LogInvestigationResult {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        let (tag, value) = codec::split_tag(deserializer, "outcome")?;
        Ok(match tag.as_str() {
            "found" => Self::Found(codec::from_value(value)?),
            "inconclusive" => Self::Inconclusive(codec::from_value(value)?),
            _ => Self::Unknown(value),
        })
    }
}
