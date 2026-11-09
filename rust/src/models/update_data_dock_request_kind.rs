// this file is @generated
use serde::{Deserialize, Deserializer, Serialize, Serializer};

use super::update_data_dock_request_kind_trino_internal_variant::UpdateDataDockRequestKindTrinoInternalVariant;
use crate::models::codec;

/// Variants are told apart by `type`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub enum UpdateDataDockRequestKind {
    TrinoInternal(Box<UpdateDataDockRequestKindTrinoInternalVariant>),
    /// A variant this version of the SDK does not know yet, as received.
    Unknown(serde_json::Value),
}

impl UpdateDataDockRequestKind {
    /// The `type` value of this variant.
    #[must_use]
    pub fn tag(&self) -> Option<&str> {
        match self {
            Self::TrinoInternal(_) => Some("TrinoInternal"),
            Self::Unknown(value) => value.get("type")?.as_str(),
        }
    }
}

impl From<UpdateDataDockRequestKindTrinoInternalVariant> for UpdateDataDockRequestKind {
    fn from(value: UpdateDataDockRequestKindTrinoInternalVariant) -> Self {
        Self::TrinoInternal(Box::new(value))
    }
}

impl Serialize for UpdateDataDockRequestKind {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        match self {
            Self::TrinoInternal(value) => {
                codec::internally_tagged(serializer, "type", "TrinoInternal", value)
            }
            Self::Unknown(value) => value.serialize(serializer),
        }
    }
}

impl<'de> Deserialize<'de> for UpdateDataDockRequestKind {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        let (tag, value) = codec::split_tag(deserializer, "type")?;
        Ok(match tag.as_str() {
            "TrinoInternal" => Self::TrinoInternal(codec::from_value(value)?),
            _ => Self::Unknown(value),
        })
    }
}
