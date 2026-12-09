// this file is @generated
use super::code_file_status::CodeFileStatus;

/// A file a comparison changed.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CodeFileChange {
    /// From the repository root.
    pub path: String,

    pub status: CodeFileStatus,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CodeFileChange {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(path: impl Into<String>, status: impl Into<CodeFileStatus>) -> Self {
        Self {
            path: path.into(),
            status: status.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CodeFileChange {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("path")?;
        let field_1 = fields.required("status")?;
        let rest = fields.rest()?;
        Ok(Self {
            path: field_0,
            status: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CodeFileChange {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("path", &self.path)?;
        out.put("status", &self.status)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CodeFileChange {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CodeFileChange {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
