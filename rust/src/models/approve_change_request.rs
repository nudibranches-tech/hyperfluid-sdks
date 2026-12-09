// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct ApproveChangeRequest {
    /// The rule whose approval is given, at the version `can_approve` gives.
    pub rule_id: uuid::Uuid,

    pub rule_version: i32,

    /// The subject the caller saw: an approval of anything else is 409 `approval_not_current`.
    pub subject_hash: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ApproveChangeRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(rule_id: uuid::Uuid, rule_version: i32, subject_hash: impl Into<String>) -> Self {
        Self {
            rule_id,
            rule_version,
            subject_hash: subject_hash.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ApproveChangeRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("rule_id")?;
        let field_1 = fields.required("rule_version")?;
        let field_2 = fields.required("subject_hash")?;
        let rest = fields.rest()?;
        Ok(Self {
            rule_id: field_0,
            rule_version: field_1,
            subject_hash: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ApproveChangeRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("rule_id", &self.rule_id)?;
        out.put("rule_version", &self.rule_version)?;
        out.put("subject_hash", &self.subject_hash)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ApproveChangeRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ApproveChangeRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
