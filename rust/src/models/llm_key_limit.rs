// this file is @generated
use serde::{Deserialize, Deserializer, Serialize, Serializer};

use super::{
    llm_key_limit_budget_variant::LlmKeyLimitBudgetVariant,
    llm_key_limit_rate_variant::LlmKeyLimitRateVariant,
};
use crate::models::codec;

/// One limit of an API key, and the value asked for.
///
/// Variants are told apart by `type`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub enum LlmKeyLimit {
    Budget(LlmKeyLimitBudgetVariant),
    Rate(LlmKeyLimitRateVariant),
    /// A variant this version of the SDK does not know yet, as received.
    Unknown(serde_json::Value),
}

impl LlmKeyLimit {
    /// The `type` value of this variant.
    #[must_use]
    pub fn tag(&self) -> Option<&str> {
        match self {
            Self::Budget(_) => Some("budget"),
            Self::Rate(_) => Some("rate"),
            Self::Unknown(value) => value.get("type")?.as_str(),
        }
    }
}

impl From<LlmKeyLimitBudgetVariant> for LlmKeyLimit {
    fn from(value: LlmKeyLimitBudgetVariant) -> Self {
        Self::Budget(value)
    }
}

impl From<LlmKeyLimitRateVariant> for LlmKeyLimit {
    fn from(value: LlmKeyLimitRateVariant) -> Self {
        Self::Rate(value)
    }
}

impl Serialize for LlmKeyLimit {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        match self {
            Self::Budget(value) => codec::internally_tagged(serializer, "type", "budget", value),
            Self::Rate(value) => codec::internally_tagged(serializer, "type", "rate", value),
            Self::Unknown(value) => value.serialize(serializer),
        }
    }
}

impl<'de> Deserialize<'de> for LlmKeyLimit {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        let (tag, value) = codec::split_tag(deserializer, "type")?;
        Ok(match tag.as_str() {
            "budget" => Self::Budget(codec::from_value(value)?),
            "rate" => Self::Rate(codec::from_value(value)?),
            _ => Self::Unknown(value),
        })
    }
}
