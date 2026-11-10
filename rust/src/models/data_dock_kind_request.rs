// this file is @generated
use serde::{Deserialize, Deserializer, Serialize, Serializer};

use super::data_dock_kind_request_trino_internal_variant::DataDockKindRequestTrinoInternalVariant;
use crate::models::codec;

/// Variants are told apart by `type`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub enum DataDockKindRequest {
    TrinoInternal(Box<DataDockKindRequestTrinoInternalVariant>),
    /// A variant this version of the SDK does not know yet, as received.
    Unknown(serde_json::Value),
}

impl DataDockKindRequest {
    /// The `type` value of this variant.
    #[must_use]
    pub fn tag(&self) -> Option<&str> {
        match self {
            Self::TrinoInternal(_) => Some("TrinoInternal"),
            Self::Unknown(value) => value.get("type")?.as_str(),
        }
    }
}

impl From<DataDockKindRequestTrinoInternalVariant> for DataDockKindRequest {
    fn from(value: DataDockKindRequestTrinoInternalVariant) -> Self {
        Self::TrinoInternal(Box::new(value))
    }
}

impl Serialize for DataDockKindRequest {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        match self {
            Self::TrinoInternal(value) => {
                codec::internally_tagged(serializer, "type", "TrinoInternal", value)
            }
            Self::Unknown(value) => value.serialize(serializer),
        }
    }
}

impl<'de> Deserialize<'de> for DataDockKindRequest {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        let (tag, value) = codec::split_tag(deserializer, "type")?;
        Ok(match tag.as_str() {
            "TrinoInternal" => Self::TrinoInternal(codec::from_value(value)?),
            _ => Self::Unknown(value),
        })
    }
}
