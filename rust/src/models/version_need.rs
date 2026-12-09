// this file is @generated
use super::ygg_resource_kind::YggResourceKind;

/// Something a version needs from the platform, in everyday words.
#[derive(Clone, Debug, PartialEq)]
pub struct VersionNeed {
    pub kind: YggResourceKind,

    /// What a model is for: `chat`, `embeddings`, `ocr` or `vision` (`chat` when absent). Only for
    /// a model.
    pub model: Option<String>,

    /// What it is, as the person reads it ("A database for the team").
    pub purpose: String,

    /// Why the version needs it, in one short sentence.
    pub why: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl VersionNeed {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(kind: impl Into<YggResourceKind>, purpose: impl Into<String>) -> Self {
        Self {
            kind: kind.into(),
            model: None,
            purpose: purpose.into(),
            why: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `model`.
    #[must_use]
    pub fn model(mut self, model: impl Into<String>) -> Self {
        self.model = Some(model.into());
        self
    }

    /// Sets `why`.
    #[must_use]
    pub fn why(mut self, why: impl Into<String>) -> Self {
        self.why = Some(why.into());
        self
    }
}

impl crate::models::codec::Decode for VersionNeed {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("kind")?;
        let field_1 = fields.optional("model")?;
        let field_2 = fields.required("purpose")?;
        let field_3 = fields.optional("why")?;
        let rest = fields.rest()?;
        Ok(Self {
            kind: field_0,
            model: field_1,
            purpose: field_2,
            why: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for VersionNeed {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("kind", &self.kind)?;
        crate::models::codec::put_some(out, "model", &self.model)?;
        out.put("purpose", &self.purpose)?;
        crate::models::codec::put_some(out, "why", &self.why)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for VersionNeed {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for VersionNeed {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
