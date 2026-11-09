// this file is @generated
use serde::{Deserialize, Deserializer, Serialize, Serializer};

use super::data_dock_kind_external_response_trino_internal_variant::DataDockKindExternalResponseTrinoInternalVariant;
use crate::models::codec;

/// Variants are told apart by `type`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub enum DataDockKindExternalResponse {
    TrinoInternal(Box<DataDockKindExternalResponseTrinoInternalVariant>),
    /// A variant this version of the SDK does not know yet, as received.
    Unknown(serde_json::Value),
}

impl DataDockKindExternalResponse {
    /// The `type` value of this variant.
    #[must_use]
    pub fn tag(&self) -> Option<&str> {
        match self {
            Self::TrinoInternal(_) => Some("TrinoInternal"),
            Self::Unknown(value) => value.get("type")?.as_str(),
        }
    }
}

impl From<DataDockKindExternalResponseTrinoInternalVariant> for DataDockKindExternalResponse {
    fn from(value: DataDockKindExternalResponseTrinoInternalVariant) -> Self {
        Self::TrinoInternal(Box::new(value))
    }
}

impl Serialize for DataDockKindExternalResponse {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        match self {
            Self::TrinoInternal(value) => {
                codec::internally_tagged(serializer, "type", "TrinoInternal", value)
            }
            Self::Unknown(value) => value.serialize(serializer),
        }
    }
}

impl<'de> Deserialize<'de> for DataDockKindExternalResponse {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        let (tag, value) = codec::split_tag(deserializer, "type")?;
        Ok(match tag.as_str() {
            "TrinoInternal" => Self::TrinoInternal(codec::from_value(value)?),
            _ => Self::Unknown(value),
        })
    }
}
