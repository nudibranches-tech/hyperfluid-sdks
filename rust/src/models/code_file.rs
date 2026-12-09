// this file is @generated
use super::code_unreadable::CodeUnreadable;

/// One file of a product at a commit.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CodeFile {
    pub blob_sha: String,

    /// Absent when `unreadable` says why.
    pub content: Option<String>,

    pub path: String,

    pub rev: String,

    pub size: i64,

    pub unreadable: Option<CodeUnreadable>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CodeFile {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        blob_sha: impl Into<String>,
        path: impl Into<String>,
        rev: impl Into<String>,
        size: i64,
    ) -> Self {
        Self {
            blob_sha: blob_sha.into(),
            content: None,
            path: path.into(),
            rev: rev.into(),
            size,
            unreadable: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CodeFile {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("blob_sha")?;
        let field_1 = fields.optional("content")?;
        let field_2 = fields.required("path")?;
        let field_3 = fields.required("rev")?;
        let field_4 = fields.required("size")?;
        let field_5 = fields.optional("unreadable")?;
        let rest = fields.rest()?;
        Ok(Self {
            blob_sha: field_0,
            content: field_1,
            path: field_2,
            rev: field_3,
            size: field_4,
            unreadable: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CodeFile {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("blob_sha", &self.blob_sha)?;
        crate::models::codec::put_some(out, "content", &self.content)?;
        out.put("path", &self.path)?;
        out.put("rev", &self.rev)?;
        out.put("size", &self.size)?;
        crate::models::codec::put_some(out, "unreadable", &self.unreadable)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CodeFile {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CodeFile {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
