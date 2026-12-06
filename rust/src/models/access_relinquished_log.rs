// this file is @generated

/// The requester gave access back (ADR-0077 cycle 2, B11): the writes of the
/// request and of the renewals chained to it were undone on the slot, and the
/// renewals still waiting were cancelled in the same transaction.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AccessRelinquishedLog {
    /// The open or approved renewals that were cancelled with it.
    pub cancelled_request_ids: Option<Vec<uuid::Uuid>>,

    /// The grant the slot was held by.
    pub grant_id: uuid::Uuid,

    pub organization_id: uuid::Uuid,

    /// `relinquished` (the grant was deleted) or `reverted` (an earlier writer
    /// outside the chain still holds the slot, so its end came back).
    pub outcome: String,

    /// The request the member gave back.
    pub request_id: uuid::Uuid,

    pub requester_id: uuid::Uuid,

    /// The end the slot went back to, for `reverted`; absent when the earlier
    /// writer's access has no end.
    pub restored_expires_at: Option<chrono::DateTime<chrono::Utc>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AccessRelinquishedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        grant_id: uuid::Uuid,
        organization_id: uuid::Uuid,
        outcome: impl Into<String>,
        request_id: uuid::Uuid,
        requester_id: uuid::Uuid,
    ) -> Self {
        Self {
            cancelled_request_ids: None,
            grant_id,
            organization_id,
            outcome: outcome.into(),
            request_id,
            requester_id,
            restored_expires_at: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AccessRelinquishedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("cancelled_request_ids")?;
        let field_1 = fields.required("grant_id")?;
        let field_2 = fields.required("organization_id")?;
        let field_3 = fields.required("outcome")?;
        let field_4 = fields.required("request_id")?;
        let field_5 = fields.required("requester_id")?;
        let field_6 = fields.optional("restored_expires_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            cancelled_request_ids: field_0,
            grant_id: field_1,
            organization_id: field_2,
            outcome: field_3,
            request_id: field_4,
            requester_id: field_5,
            restored_expires_at: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AccessRelinquishedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "cancelled_request_ids", &self.cancelled_request_ids)?;
        out.put("grant_id", &self.grant_id)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("outcome", &self.outcome)?;
        out.put("request_id", &self.request_id)?;
        out.put("requester_id", &self.requester_id)?;
        crate::models::codec::put_some(out, "restored_expires_at", &self.restored_expires_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AccessRelinquishedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AccessRelinquishedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
