// this file is @generated
use serde::{Deserialize, Deserializer, Serialize, Serializer};

use super::{
    label_type_dynamic_variant::LabelTypeDynamicVariant,
    label_type_static_variant::LabelTypeStaticVariant,
};
use crate::models::codec;

/// Full label definition supporting both static and dynamic types.
/// This is the primary type used for document classification labels.
///
/// Example YAML:
/// ```yaml
/// # Static label
/// - id: facture_eau
///   type: static
///   description: "Water utility invoices"
///
/// # Dynamic label with placeholders
/// - id: travaux
///   type: dynamic
///   description: "Construction work documents"
///   format: "TRAVAUX/{year}/{date}-{work_name}"
///   placeholders:
///     - id: year
///       source: "Extract the year from the document"
///       format: "YYYY"
///       rules: ["Must be 4 digits"]
/// ```
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct Label {
    /// Human-readable description for LLM classification
    pub description: String,

    /// Unique identifier for this label
    pub id: String,

    #[serde(flatten)]
    pub content: LabelContent,
}

/// Variants are told apart by `type`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub enum LabelContent {
    Static(LabelTypeStaticVariant),
    Dynamic(LabelTypeDynamicVariant),
    /// A variant this version of the SDK does not know yet, as received.
    Unknown(serde_json::Value),
}

impl LabelContent {
    /// The `type` value of this variant.
    #[must_use]
    pub fn tag(&self) -> Option<&str> {
        match self {
            Self::Static(_) => Some("static"),
            Self::Dynamic(_) => Some("dynamic"),
            Self::Unknown(value) => value.get("type")?.as_str(),
        }
    }
}

impl Serialize for LabelContent {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        match self {
            Self::Static(value) => codec::internally_tagged(serializer, "type", "static", value),
            Self::Dynamic(value) => codec::internally_tagged(serializer, "type", "dynamic", value),
            Self::Unknown(value) => value.serialize(serializer),
        }
    }
}

impl<'de> Deserialize<'de> for LabelContent {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        let (tag, value) = codec::split_tag(deserializer, "type")?;
        Ok(match tag.as_str() {
            "static" => Self::Static(codec::from_value(value)?),
            "dynamic" => Self::Dynamic(codec::from_value(value)?),
            _ => Self::Unknown(value),
        })
    }
}
