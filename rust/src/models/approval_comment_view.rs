// this file is @generated

/// The note one approval carries.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ApprovalCommentView {
    pub approval_id: uuid::Uuid,

    pub text: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ApprovalCommentView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(approval_id: uuid::Uuid, text: impl Into<String>) -> Self {
        Self {
            approval_id,
            text: text.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ApprovalCommentView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("approval_id")?;
        let field_1 = fields.required("text")?;
        let rest = fields.rest()?;
        Ok(Self {
            approval_id: field_0,
            text: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ApprovalCommentView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("approval_id", &self.approval_id)?;
        out.put("text", &self.text)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ApprovalCommentView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ApprovalCommentView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
