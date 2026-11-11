// this file is @generated
use serde::{Deserialize, Deserializer, Serialize, Serializer};

use super::{
    system_one_question_choice_variant::SystemOneQuestionChoiceVariant,
    system_one_question_noul_variant::SystemOneQuestionNoulVariant,
    system_one_question_score_variant::SystemOneQuestionScoreVariant,
};
use crate::models::codec;

/// `instructions` and every description accept a string, an object or an
/// array; a non-string is read as its JSON text.
///
/// Variants are told apart by `type`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub enum SystemOneQuestion {
    Choice(SystemOneQuestionChoiceVariant),
    Noul(SystemOneQuestionNoulVariant),
    Score(SystemOneQuestionScoreVariant),
    /// A variant this version of the SDK does not know yet, as received.
    Unknown(serde_json::Value),
}

impl SystemOneQuestion {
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

impl From<SystemOneQuestionChoiceVariant> for SystemOneQuestion {
    fn from(value: SystemOneQuestionChoiceVariant) -> Self {
        Self::Choice(value)
    }
}

impl From<SystemOneQuestionNoulVariant> for SystemOneQuestion {
    fn from(value: SystemOneQuestionNoulVariant) -> Self {
        Self::Noul(value)
    }
}

impl From<SystemOneQuestionScoreVariant> for SystemOneQuestion {
    fn from(value: SystemOneQuestionScoreVariant) -> Self {
        Self::Score(value)
    }
}

impl Serialize for SystemOneQuestion {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        match self {
            Self::Choice(value) => codec::internally_tagged(serializer, "type", "choice", value),
            Self::Noul(value) => codec::internally_tagged(serializer, "type", "noul", value),
            Self::Score(value) => codec::internally_tagged(serializer, "type", "score", value),
            Self::Unknown(value) => value.serialize(serializer),
        }
    }
}

impl<'de> Deserialize<'de> for SystemOneQuestion {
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
