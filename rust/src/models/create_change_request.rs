// this file is @generated
use super::{change_kind::ChangeKind, start_from::StartFrom};

#[derive(Clone, Debug, PartialEq)]
pub struct CreateChangeRequest {
    pub kind: Option<Option<ChangeKind>>,

    /// What the expert wants, in their words; required by `assist`.
    pub sentence: Option<Option<String>>,

    /// The folder of the Change under `openspec/changes/`; made from the title when absent.
    pub slug: Option<Option<String>>,

    pub start_from: StartFrom,

    pub title: String,

    pub why: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateChangeRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        start_from: impl Into<StartFrom>,
        title: impl Into<String>,
        why: impl Into<String>,
    ) -> Self {
        Self {
            kind: None,
            sentence: None,
            slug: None,
            start_from: start_from.into(),
            title: title.into(),
            why: why.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `kind`.
    #[must_use]
    pub fn kind(mut self, kind: impl Into<ChangeKind>) -> Self {
        self.kind = Some(Some(kind.into()));
        self
    }

    /// Sends `kind` as `null`, clearing it.
    #[must_use]
    pub fn clear_kind(mut self) -> Self {
        self.kind = Some(None);
        self
    }

    /// Sets `sentence`.
    #[must_use]
    pub fn sentence(mut self, sentence: impl Into<String>) -> Self {
        self.sentence = Some(Some(sentence.into()));
        self
    }

    /// Sends `sentence` as `null`, clearing it.
    #[must_use]
    pub fn clear_sentence(mut self) -> Self {
        self.sentence = Some(None);
        self
    }

    /// Sets `slug`.
    #[must_use]
    pub fn slug(mut self, slug: impl Into<String>) -> Self {
        self.slug = Some(Some(slug.into()));
        self
    }

    /// Sends `slug` as `null`, clearing it.
    #[must_use]
    pub fn clear_slug(mut self) -> Self {
        self.slug = Some(None);
        self
    }
}

impl crate::models::codec::Decode for CreateChangeRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("kind")?;
        let field_1 = fields.nullable("sentence")?;
        let field_2 = fields.nullable("slug")?;
        let field_3 = fields.required("start_from")?;
        let field_4 = fields.required("title")?;
        let field_5 = fields.required("why")?;
        let rest = fields.rest()?;
        Ok(Self {
            kind: field_0,
            sentence: field_1,
            slug: field_2,
            start_from: field_3,
            title: field_4,
            why: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateChangeRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "kind", &self.kind)?;
        crate::models::codec::put_some(out, "sentence", &self.sentence)?;
        crate::models::codec::put_some(out, "slug", &self.slug)?;
        out.put("start_from", &self.start_from)?;
        out.put("title", &self.title)?;
        out.put("why", &self.why)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateChangeRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateChangeRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
