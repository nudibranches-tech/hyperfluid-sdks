// this file is @generated
use super::ygg_resource_kind::YggResourceKind;

/// A resource a choice would need, as the reader names it.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ChoiceNeed {
    pub kind: YggResourceKind,

    /// For a `model`: what it is for (`chat`, `embeddings`, `ocr`, `vision`).
    pub purpose: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ChoiceNeed {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(kind: impl Into<YggResourceKind>) -> Self {
        Self {
            kind: kind.into(),
            purpose: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ChoiceNeed {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("kind")?;
        let field_1 = fields.optional("purpose")?;
        let rest = fields.rest()?;
        Ok(Self {
            kind: field_0,
            purpose: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ChoiceNeed {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("kind", &self.kind)?;
        crate::models::codec::put_some(out, "purpose", &self.purpose)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ChoiceNeed {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ChoiceNeed {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
