// this file is @generated
use super::draft_preview::DraftPreview;

/// The live draft of a Change for the caller, when there is one.
#[derive(Clone, Debug, Default, PartialEq)]
#[non_exhaustive]
pub struct DraftPreviewView {
    pub draft_preview: Option<DraftPreview>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DraftPreviewView {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            draft_preview: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DraftPreviewView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("draft_preview")?;
        let rest = fields.rest()?;
        Ok(Self {
            draft_preview: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DraftPreviewView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "draft_preview", &self.draft_preview)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DraftPreviewView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DraftPreviewView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
