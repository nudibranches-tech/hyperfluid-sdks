// this file is @generated

/// What the caller may do on this session.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CodeSessionAccessDto {
    pub can_delete: bool,

    pub can_fork: bool,

    /// Rename, share, suspend, open a pull request or a terminal.
    pub can_manage: bool,

    /// Prompt, answer permissions and questions, abort, compact.
    pub can_prompt: bool,

    /// Read the conversation, files and changes, and follow the events.
    pub can_read_transcript: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CodeSessionAccessDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        can_delete: bool,
        can_fork: bool,
        can_manage: bool,
        can_prompt: bool,
        can_read_transcript: bool,
    ) -> Self {
        Self {
            can_delete,
            can_fork,
            can_manage,
            can_prompt,
            can_read_transcript,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CodeSessionAccessDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("can_delete")?;
        let field_1 = fields.required("can_fork")?;
        let field_2 = fields.required("can_manage")?;
        let field_3 = fields.required("can_prompt")?;
        let field_4 = fields.required("can_read_transcript")?;
        let rest = fields.rest()?;
        Ok(Self {
            can_delete: field_0,
            can_fork: field_1,
            can_manage: field_2,
            can_prompt: field_3,
            can_read_transcript: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CodeSessionAccessDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("can_delete", &self.can_delete)?;
        out.put("can_fork", &self.can_fork)?;
        out.put("can_manage", &self.can_manage)?;
        out.put("can_prompt", &self.can_prompt)?;
        out.put("can_read_transcript", &self.can_read_transcript)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CodeSessionAccessDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CodeSessionAccessDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
