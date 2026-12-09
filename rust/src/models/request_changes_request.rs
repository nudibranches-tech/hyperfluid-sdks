// this file is @generated

/// Request changes on a Change in review instead of giving an approval a rule asks of it, at the
/// subject the reviewer read (as `can_approve` gives it): the Change goes back to its author as a
/// draft.
#[derive(Clone, Debug, PartialEq)]
pub struct RequestChangesRequest {
    /// What has to change, 1 to 4000 characters once trimmed.
    pub body: String,

    /// The rule whose approval the reviewer would give.
    pub rule_id: uuid::Uuid,

    /// The subject the reviewer read: a request about anything else is 409 `approval_not_current`.
    pub subject_hash: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RequestChangesRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        body: impl Into<String>,
        rule_id: uuid::Uuid,
        subject_hash: impl Into<String>,
    ) -> Self {
        Self {
            body: body.into(),
            rule_id,
            subject_hash: subject_hash.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RequestChangesRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("body")?;
        let field_1 = fields.required("rule_id")?;
        let field_2 = fields.required("subject_hash")?;
        let rest = fields.rest()?;
        Ok(Self {
            body: field_0,
            rule_id: field_1,
            subject_hash: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RequestChangesRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("body", &self.body)?;
        out.put("rule_id", &self.rule_id)?;
        out.put("subject_hash", &self.subject_hash)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RequestChangesRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RequestChangesRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
