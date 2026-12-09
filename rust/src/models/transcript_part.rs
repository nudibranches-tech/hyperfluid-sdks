// this file is @generated
use serde::{Deserialize, Deserializer, Serialize, Serializer};

use super::{
    transcript_part_command_variant::TranscriptPartCommandVariant,
    transcript_part_edit_variant::TranscriptPartEditVariant,
    transcript_part_message_variant::TranscriptPartMessageVariant,
    transcript_part_omitted_variant::TranscriptPartOmittedVariant,
};
use crate::models::codec;

/// One piece of what the Builder did, in order.
///
/// Variants are told apart by `kind`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub enum TranscriptPart {
    Message(TranscriptPartMessageVariant),
    Command(TranscriptPartCommandVariant),
    Edit(TranscriptPartEditVariant),
    Omitted(TranscriptPartOmittedVariant),
    /// A variant this version of the SDK does not know yet, as received.
    Unknown(serde_json::Value),
}

impl TranscriptPart {
    /// The `kind` value of this variant.
    #[must_use]
    pub fn tag(&self) -> Option<&str> {
        match self {
            Self::Message(_) => Some("message"),
            Self::Command(_) => Some("command"),
            Self::Edit(_) => Some("edit"),
            Self::Omitted(_) => Some("omitted"),
            Self::Unknown(value) => value.get("kind")?.as_str(),
        }
    }
}

impl From<TranscriptPartMessageVariant> for TranscriptPart {
    fn from(value: TranscriptPartMessageVariant) -> Self {
        Self::Message(value)
    }
}

impl From<TranscriptPartCommandVariant> for TranscriptPart {
    fn from(value: TranscriptPartCommandVariant) -> Self {
        Self::Command(value)
    }
}

impl From<TranscriptPartEditVariant> for TranscriptPart {
    fn from(value: TranscriptPartEditVariant) -> Self {
        Self::Edit(value)
    }
}

impl From<TranscriptPartOmittedVariant> for TranscriptPart {
    fn from(value: TranscriptPartOmittedVariant) -> Self {
        Self::Omitted(value)
    }
}

impl Serialize for TranscriptPart {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        match self {
            Self::Message(value) => codec::internally_tagged(serializer, "kind", "message", value),
            Self::Command(value) => codec::internally_tagged(serializer, "kind", "command", value),
            Self::Edit(value) => codec::internally_tagged(serializer, "kind", "edit", value),
            Self::Omitted(value) => codec::internally_tagged(serializer, "kind", "omitted", value),
            Self::Unknown(value) => value.serialize(serializer),
        }
    }
}

impl<'de> Deserialize<'de> for TranscriptPart {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        let (tag, value) = codec::split_tag(deserializer, "kind")?;
        Ok(match tag.as_str() {
            "message" => Self::Message(codec::from_value(value)?),
            "command" => Self::Command(codec::from_value(value)?),
            "edit" => Self::Edit(codec::from_value(value)?),
            "omitted" => Self::Omitted(codec::from_value(value)?),
            _ => Self::Unknown(value),
        })
    }
}
