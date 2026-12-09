// this file is @generated
use serde::{Deserialize, Deserializer, Serialize, Serializer};

use super::{
    evaluate_rules_request_change_variant::EvaluateRulesRequestChangeVariant,
    evaluate_rules_request_draft_variant::EvaluateRulesRequestDraftVariant,
};
use crate::models::codec;

/// The version to evaluate: a draft of the creation flow (a version card), or a Change.
///
/// Variants are told apart by `from`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub enum EvaluateRulesRequest {
    Draft(EvaluateRulesRequestDraftVariant),
    Change(EvaluateRulesRequestChangeVariant),
    /// A variant this version of the SDK does not know yet, as received.
    Unknown(serde_json::Value),
}

impl EvaluateRulesRequest {
    /// The `from` value of this variant.
    #[must_use]
    pub fn tag(&self) -> Option<&str> {
        match self {
            Self::Draft(_) => Some("draft"),
            Self::Change(_) => Some("change"),
            Self::Unknown(value) => value.get("from")?.as_str(),
        }
    }
}

impl From<EvaluateRulesRequestDraftVariant> for EvaluateRulesRequest {
    fn from(value: EvaluateRulesRequestDraftVariant) -> Self {
        Self::Draft(value)
    }
}

impl From<EvaluateRulesRequestChangeVariant> for EvaluateRulesRequest {
    fn from(value: EvaluateRulesRequestChangeVariant) -> Self {
        Self::Change(value)
    }
}

impl Serialize for EvaluateRulesRequest {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        match self {
            Self::Draft(value) => codec::internally_tagged(serializer, "from", "draft", value),
            Self::Change(value) => codec::internally_tagged(serializer, "from", "change", value),
            Self::Unknown(value) => value.serialize(serializer),
        }
    }
}

impl<'de> Deserialize<'de> for EvaluateRulesRequest {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        let (tag, value) = codec::split_tag(deserializer, "from")?;
        Ok(match tag.as_str() {
            "draft" => Self::Draft(codec::from_value(value)?),
            "change" => Self::Change(codec::from_value(value)?),
            _ => Self::Unknown(value),
        })
    }
}
