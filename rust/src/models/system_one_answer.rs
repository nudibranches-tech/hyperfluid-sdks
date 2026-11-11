// this file is @generated
use serde::{Deserialize, Deserializer, Serialize, Serializer};

use super::{
    system_one_answer_choice_variant::SystemOneAnswerChoiceVariant,
    system_one_answer_noul_variant::SystemOneAnswerNoulVariant,
    system_one_answer_score_variant::SystemOneAnswerScoreVariant,
};
use crate::models::codec;

/// Variants are told apart by `type`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub enum SystemOneAnswer {
    Choice(SystemOneAnswerChoiceVariant),
    Noul(SystemOneAnswerNoulVariant),
    Score(SystemOneAnswerScoreVariant),
    /// A variant this version of the SDK does not know yet, as received.
    Unknown(serde_json::Value),
}

impl SystemOneAnswer {
    /// The `type` value of this variant.
    #[must_use]
    pub fn tag(&self) -> Option<&str> {
        match self {
            Self::Choice(_) => Some("choice"),
            Self::Noul(_) => Some("noul"),
            Self::Score(_) => Some("score"),
            Self::Unknown(value) => value.get("type")?.as_str(),
        }
    }
}

impl From<SystemOneAnswerChoiceVariant> for SystemOneAnswer {
    fn from(value: SystemOneAnswerChoiceVariant) -> Self {
        Self::Choice(value)
    }
}

impl From<SystemOneAnswerNoulVariant> for SystemOneAnswer {
    fn from(value: SystemOneAnswerNoulVariant) -> Self {
        Self::Noul(value)
    }
}

impl From<SystemOneAnswerScoreVariant> for SystemOneAnswer {
    fn from(value: SystemOneAnswerScoreVariant) -> Self {
        Self::Score(value)
    }
}

impl Serialize for SystemOneAnswer {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        match self {
            Self::Choice(value) => codec::internally_tagged(serializer, "type", "choice", value),
            Self::Noul(value) => codec::internally_tagged(serializer, "type", "noul", value),
            Self::Score(value) => codec::internally_tagged(serializer, "type", "score", value),
            Self::Unknown(value) => value.serialize(serializer),
        }
    }
}

impl<'de> Deserialize<'de> for SystemOneAnswer {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        let (tag, value) = codec::split_tag(deserializer, "type")?;
        Ok(match tag.as_str() {
            "choice" => Self::Choice(codec::from_value(value)?),
            "noul" => Self::Noul(codec::from_value(value)?),
            "score" => Self::Score(codec::from_value(value)?),
            _ => Self::Unknown(value),
        })
    }
}
