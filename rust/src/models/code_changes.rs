// this file is @generated
use super::code_changed_file::CodeChangedFile;

/// The working branch against the base it started from, uncommitted work
/// included.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CodeChanges {
    /// Unified diff of every file, capped by opencode.
    pub diff: String,

    pub files: Vec<CodeChangedFile>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CodeChanges {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(diff: impl Into<String>, files: Vec<CodeChangedFile>) -> Self {
        Self {
            diff: diff.into(),
            files,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CodeChanges {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("diff")?;
        let field_1 = fields.required("files")?;
        let rest = fields.rest()?;
        Ok(Self {
            diff: field_0,
            files: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CodeChanges {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("diff", &self.diff)?;
        out.put("files", &self.files)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CodeChanges {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CodeChanges {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
