// this file is @generated
use super::instruction_file_status::InstructionFileStatus;

/// A file a run changed, between the head it started from and the head it pushed.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct InstructionFile {
    /// Lines added; absent when the forge does not count them.
    pub additions: Option<i32>,

    pub deletions: Option<i32>,

    pub path: String,

    pub status: InstructionFileStatus,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl InstructionFile {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(path: impl Into<String>, status: impl Into<InstructionFileStatus>) -> Self {
        Self {
            additions: None,
            deletions: None,
            path: path.into(),
            status: status.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for InstructionFile {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("additions")?;
        let field_1 = fields.optional("deletions")?;
        let field_2 = fields.required("path")?;
        let field_3 = fields.required("status")?;
        let rest = fields.rest()?;
        Ok(Self {
            additions: field_0,
            deletions: field_1,
            path: field_2,
            status: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for InstructionFile {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "additions", &self.additions)?;
        crate::models::codec::put_some(out, "deletions", &self.deletions)?;
        out.put("path", &self.path)?;
        out.put("status", &self.status)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for InstructionFile {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for InstructionFile {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
