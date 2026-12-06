// this file is @generated
use serde::{Deserialize, Deserializer, Serialize, Serializer};

use super::{
    next_action_keep_digging_variant::NextActionKeepDiggingVariant,
    next_action_widen_window_variant::NextActionWidenWindowVariant,
};
use crate::models::codec;

/// Variants are told apart by `kind`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub enum NextAction {
    WidenWindow(NextActionWidenWindowVariant),
    KeepDigging(NextActionKeepDiggingVariant),
    /// A variant this version of the SDK does not know yet, as received.
    Unknown(serde_json::Value),
}

impl NextAction {
    /// The `kind` value of this variant.
    #[must_use]
    pub fn tag(&self) -> Option<&str> {
        match self {
            Self::WidenWindow(_) => Some("widen_window"),
            Self::KeepDigging(_) => Some("keep_digging"),
            Self::Unknown(value) => value.get("kind")?.as_str(),
        }
    }
}

impl From<NextActionWidenWindowVariant> for NextAction {
    fn from(value: NextActionWidenWindowVariant) -> Self {
        Self::WidenWindow(value)
    }
}

impl From<NextActionKeepDiggingVariant> for NextAction {
    fn from(value: NextActionKeepDiggingVariant) -> Self {
        Self::KeepDigging(value)
    }
}

impl Serialize for NextAction {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        match self {
            Self::WidenWindow(value) => {
                codec::internally_tagged(serializer, "kind", "widen_window", value)
            }
            Self::KeepDigging(value) => {
                codec::internally_tagged(serializer, "kind", "keep_digging", value)
            }
            Self::Unknown(value) => value.serialize(serializer),
        }
    }
}

impl<'de> Deserialize<'de> for NextAction {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        let (tag, value) = codec::split_tag(deserializer, "kind")?;
        Ok(match tag.as_str() {
            "widen_window" => Self::WidenWindow(codec::from_value(value)?),
            "keep_digging" => Self::KeepDigging(codec::from_value(value)?),
            _ => Self::Unknown(value),
        })
    }
}
