// this file is @generated

/// A platform admin approved an escalated request. The platform realm has no
/// `users` row, so the decision is named by its `platform:` subject.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AccessRequestPlatformApprovedLog {
    /// The value approved when it is lower than the one asked (a quota).
    pub approved_value: Option<i64>,

    /// `platform:`.
    pub decided_by: String,

    pub organization_id: uuid::Uuid,

    pub request_id: uuid::Uuid,

    /// The end of a time-limited raise: the quota returns to what it was then.
    pub until: Option<chrono::DateTime<chrono::Utc>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AccessRequestPlatformApprovedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        decided_by: impl Into<String>,
        organization_id: uuid::Uuid,
        request_id: uuid::Uuid,
    ) -> Self {
        Self {
            approved_value: None,
            decided_by: decided_by.into(),
            organization_id,
            request_id,
            until: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AccessRequestPlatformApprovedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("approved_value")?;
        let field_1 = fields.required("decided_by")?;
        let field_2 = fields.required("organization_id")?;
        let field_3 = fields.required("request_id")?;
        let field_4 = fields.optional("until")?;
        let rest = fields.rest()?;
        Ok(Self {
            approved_value: field_0,
            decided_by: field_1,
            organization_id: field_2,
            request_id: field_3,
            until: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AccessRequestPlatformApprovedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "approved_value", &self.approved_value)?;
        out.put("decided_by", &self.decided_by)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("request_id", &self.request_id)?;
        crate::models::codec::put_some(out, "until", &self.until)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AccessRequestPlatformApprovedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AccessRequestPlatformApprovedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
