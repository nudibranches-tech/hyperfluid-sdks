// this file is @generated

/// An approval the catalog's rules ask of the Change that the caller may give right now.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct Approvable {
    /// Why the rule asks ("Apps reachable from outside are checked by IT").
    pub reason: String,

    pub rule_id: uuid::Uuid,

    pub rule_version: i32,

    /// What the approval binds to: send it back with the approval.
    pub subject_hash: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl Approvable {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        reason: impl Into<String>,
        rule_id: uuid::Uuid,
        rule_version: i32,
        subject_hash: impl Into<String>,
    ) -> Self {
        Self {
            reason: reason.into(),
            rule_id,
            rule_version,
            subject_hash: subject_hash.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for Approvable {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("reason")?;
        let field_1 = fields.required("rule_id")?;
        let field_2 = fields.required("rule_version")?;
        let field_3 = fields.required("subject_hash")?;
        let rest = fields.rest()?;
        Ok(Self {
            reason: field_0,
            rule_id: field_1,
            rule_version: field_2,
            subject_hash: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for Approvable {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("reason", &self.reason)?;
        out.put("rule_id", &self.rule_id)?;
        out.put("rule_version", &self.rule_version)?;
        out.put("subject_hash", &self.subject_hash)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for Approvable {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for Approvable {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
