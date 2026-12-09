// this file is @generated
use super::edited_proposal::EditedProposal;

/// "Keep" proposals (as proposed, or with the person's words), or "Keep all from files".
#[derive(Clone, Debug, Default, PartialEq)]
pub struct KeepDescribeRequest {
    /// Proposals kept with the person's words: the item's body, the Part, or `{content}` of an
    /// Interface file.
    pub edits: Option<Vec<EditedProposal>>,

    /// Every proposal read from files and still proposed.
    pub from_files: Option<bool>,

    pub ids: Option<Vec<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl KeepDescribeRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            edits: None,
            from_files: None,
            ids: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `edits`.
    #[must_use]
    pub fn edits(mut self, edits: impl Into<Vec<EditedProposal>>) -> Self {
        self.edits = Some(edits.into());
        self
    }

    /// Sets `from_files`.
    #[must_use]
    pub fn from_files(mut self, from_files: impl Into<bool>) -> Self {
        self.from_files = Some(from_files.into());
        self
    }

    /// Sets `ids`.
    #[must_use]
    pub fn ids(mut self, ids: impl Into<Vec<String>>) -> Self {
        self.ids = Some(ids.into());
        self
    }
}

impl crate::models::codec::Decode for KeepDescribeRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("edits")?;
        let field_1 = fields.optional("from_files")?;
        let field_2 = fields.optional("ids")?;
        let rest = fields.rest()?;
        Ok(Self {
            edits: field_0,
            from_files: field_1,
            ids: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for KeepDescribeRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "edits", &self.edits)?;
        crate::models::codec::put_some(out, "from_files", &self.from_files)?;
        crate::models::codec::put_some(out, "ids", &self.ids)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for KeepDescribeRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for KeepDescribeRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
