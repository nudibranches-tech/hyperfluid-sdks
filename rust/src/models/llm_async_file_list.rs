// this file is @generated
use super::llm_async_file_view::LlmAsyncFileView;

/// One page of files, newest first.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct LlmAsyncFileList {
    pub data: Vec<LlmAsyncFileView>,

    pub has_more: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl LlmAsyncFileList {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data: Vec<LlmAsyncFileView>, has_more: bool) -> Self {
        Self {
            data,
            has_more,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for LlmAsyncFileList {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("data")?;
        let field_1 = fields.required("has_more")?;
        let rest = fields.rest()?;
        Ok(Self {
            data: field_0,
            has_more: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for LlmAsyncFileList {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("data", &self.data)?;
        out.put("has_more", &self.has_more)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for LlmAsyncFileList {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for LlmAsyncFileList {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
