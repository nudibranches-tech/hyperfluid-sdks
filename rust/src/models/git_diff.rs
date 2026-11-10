// this file is @generated
use super::git_file_status::GitFileStatus;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct GitDiff {
    /// True when the working tree has no changes.
    pub clean: bool,

    /// Full `git diff` (unstaged working-tree changes), capped.
    pub diff: String,

    pub files: Vec<GitFileStatus>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl GitDiff {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(clean: bool, diff: impl Into<String>, files: Vec<GitFileStatus>) -> Self {
        Self {
            clean,
            diff: diff.into(),
            files,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for GitDiff {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("clean")?;
        let field_1 = fields.required("diff")?;
        let field_2 = fields.required("files")?;
        let rest = fields.rest()?;
        Ok(Self {
            clean: field_0,
            diff: field_1,
            files: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for GitDiff {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("clean", &self.clean)?;
        out.put("diff", &self.diff)?;
        out.put("files", &self.files)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for GitDiff {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for GitDiff {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
