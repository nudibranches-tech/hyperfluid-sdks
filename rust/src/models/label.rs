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
#[derive(Clone, Debug, PartialEq)]
pub struct Label {
    /// Human-readable description for LLM classification
    pub description: String,

    /// Unique identifier for this label
    pub id: String,

    pub content: LabelContent,
}

impl crate::models::codec::Decode for Label {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("description")?;
        let field_1 = fields.required("id")?;
        let rest = fields.rest()?;
        Ok(Self {
            description: field_0,
            id: field_1,
            content: rest,
        })
    }
}

impl crate::models::codec::Encode for Label {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("description", &self.description)?;
        out.put("id", &self.id)?;
        crate::models::codec::flatten(out, &self.content)
    }
}

impl serde::Serialize for Label {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for Label {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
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

impl From<LabelTypeStaticVariant> for LabelContent {
    fn from(value: LabelTypeStaticVariant) -> Self {
        Self::Static(value)
    }
}

impl From<LabelTypeDynamicVariant> for LabelContent {
    fn from(value: LabelTypeDynamicVariant) -> Self {
        Self::Dynamic(value)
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
