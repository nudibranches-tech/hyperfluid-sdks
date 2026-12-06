// this file is @generated
use super::invalidation_reason::InvalidationReason;

/// An approval that stopped counting, kept in the record of the request.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct InvalidatedApprovalView {
    pub approved_at: chrono::DateTime<chrono::Utc>,

    /// The approver; absent once their account is gone.
    pub approver_id: Option<uuid::Uuid>,

    /// The name the approver had, never an address.
    pub display: String,

    /// The id the approval had while it counted.
    pub id: uuid::Uuid,

    pub invalidated_at: chrono::DateTime<chrono::Utc>,

    pub reason: InvalidationReason,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl InvalidatedApprovalView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        approved_at: chrono::DateTime<chrono::Utc>,
        display: impl Into<String>,
        id: uuid::Uuid,
        invalidated_at: chrono::DateTime<chrono::Utc>,
        reason: impl Into<InvalidationReason>,
    ) -> Self {
        Self {
            approved_at,
            approver_id: None,
            display: display.into(),
            id,
            invalidated_at,
            reason: reason.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for InvalidatedApprovalView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("approved_at")?;
        let field_1 = fields.optional("approver_id")?;
        let field_2 = fields.required("display")?;
        let field_3 = fields.required("id")?;
        let field_4 = fields.required("invalidated_at")?;
        let field_5 = fields.required("reason")?;
        let rest = fields.rest()?;
        Ok(Self {
            approved_at: field_0,
            approver_id: field_1,
            display: field_2,
            id: field_3,
            invalidated_at: field_4,
            reason: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for InvalidatedApprovalView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("approved_at", &self.approved_at)?;
        crate::models::codec::put_some(out, "approver_id", &self.approver_id)?;
        out.put("display", &self.display)?;
        out.put("id", &self.id)?;
        out.put("invalidated_at", &self.invalidated_at)?;
        out.put("reason", &self.reason)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for InvalidatedApprovalView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for InvalidatedApprovalView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
