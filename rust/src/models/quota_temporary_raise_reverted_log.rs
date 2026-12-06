// this file is @generated

/// The job ended a time-limited quota raise (ADR-0077 cycle 2, D-C2-11).
/// `outcome` is `reverted` when the limit went back to what it was, `settled`
/// when it already was, `needs_review` when someone changed it in the meantime
/// (nothing was written; a platform administrator decides).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct QuotaTemporaryRaiseRevertedLog {
    /// The limit, by its name in the organization's custom limits.
    pub field: String,

    pub organization_id: uuid::Uuid,

    pub outcome: String,

    pub raised_to: i64,

    pub request_id: uuid::Uuid,

    /// The override it goes back to; absent when it had none (the plan applies).
    pub reverted_to: Option<i64>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl QuotaTemporaryRaiseRevertedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        field: impl Into<String>,
        organization_id: uuid::Uuid,
        outcome: impl Into<String>,
        raised_to: i64,
        request_id: uuid::Uuid,
    ) -> Self {
        Self {
            field: field.into(),
            organization_id,
            outcome: outcome.into(),
            raised_to,
            request_id,
            reverted_to: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for QuotaTemporaryRaiseRevertedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("field")?;
        let field_1 = fields.required("organization_id")?;
        let field_2 = fields.required("outcome")?;
        let field_3 = fields.required("raised_to")?;
        let field_4 = fields.required("request_id")?;
        let field_5 = fields.optional("reverted_to")?;
        let rest = fields.rest()?;
        Ok(Self {
            field: field_0,
            organization_id: field_1,
            outcome: field_2,
            raised_to: field_3,
            request_id: field_4,
            reverted_to: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for QuotaTemporaryRaiseRevertedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("field", &self.field)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("outcome", &self.outcome)?;
        out.put("raised_to", &self.raised_to)?;
        out.put("request_id", &self.request_id)?;
        crate::models::codec::put_some(out, "reverted_to", &self.reverted_to)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for QuotaTemporaryRaiseRevertedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for QuotaTemporaryRaiseRevertedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
