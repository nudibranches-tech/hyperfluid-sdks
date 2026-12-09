// this file is @generated
use super::{
    code_file_status::CodeFileStatus, code_unreadable::CodeUnreadable, diff_hunk::DiffHunk,
};

/// One file of a comparison, line by line.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct FileDiff {
    pub additions: i32,

    pub base: Option<String>,

    pub deletions: i32,

    pub head: String,

    pub hunks: Vec<DiffHunk>,

    pub path: String,

    pub status: CodeFileStatus,

    pub unreadable: Option<CodeUnreadable>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FileDiff {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        additions: i32,
        deletions: i32,
        head: impl Into<String>,
        hunks: Vec<DiffHunk>,
        path: impl Into<String>,
        status: impl Into<CodeFileStatus>,
    ) -> Self {
        Self {
            additions,
            base: None,
            deletions,
            head: head.into(),
            hunks,
            path: path.into(),
            status: status.into(),
            unreadable: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for FileDiff {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("additions")?;
        let field_1 = fields.optional("base")?;
        let field_2 = fields.required("deletions")?;
        let field_3 = fields.required("head")?;
        let field_4 = fields.required("hunks")?;
        let field_5 = fields.required("path")?;
        let field_6 = fields.required("status")?;
        let field_7 = fields.optional("unreadable")?;
        let rest = fields.rest()?;
        Ok(Self {
            additions: field_0,
            base: field_1,
            deletions: field_2,
            head: field_3,
            hunks: field_4,
            path: field_5,
            status: field_6,
            unreadable: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for FileDiff {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("additions", &self.additions)?;
        crate::models::codec::put_some(out, "base", &self.base)?;
        out.put("deletions", &self.deletions)?;
        out.put("head", &self.head)?;
        out.put("hunks", &self.hunks)?;
        out.put("path", &self.path)?;
        out.put("status", &self.status)?;
        crate::models::codec::put_some(out, "unreadable", &self.unreadable)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for FileDiff {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for FileDiff {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
