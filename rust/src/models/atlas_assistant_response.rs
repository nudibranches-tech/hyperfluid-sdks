// this file is @generated
use super::{
    atlas_assistant_source::AtlasAssistantSource, atlas_assistant_status::AtlasAssistantStatus,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AtlasAssistantResponse {
    pub answer: String,

    pub model: Option<String>,

    pub sources: Vec<AtlasAssistantSource>,

    pub status: AtlasAssistantStatus,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AtlasAssistantResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        answer: impl Into<String>,
        sources: Vec<AtlasAssistantSource>,
        status: impl Into<AtlasAssistantStatus>,
    ) -> Self {
        Self {
            answer: answer.into(),
            model: None,
            sources,
            status: status.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AtlasAssistantResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("answer")?;
        let field_1 = fields.optional("model")?;
        let field_2 = fields.required("sources")?;
        let field_3 = fields.required("status")?;
        let rest = fields.rest()?;
        Ok(Self {
            answer: field_0,
            model: field_1,
            sources: field_2,
            status: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AtlasAssistantResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("answer", &self.answer)?;
        crate::models::codec::put_some(out, "model", &self.model)?;
        out.put("sources", &self.sources)?;
        out.put("status", &self.status)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AtlasAssistantResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AtlasAssistantResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
