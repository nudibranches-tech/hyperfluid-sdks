// this file is @generated

/// A recorded approval failed the eligibility re-check (the approver lost the
/// access they were approving with, or left the organization), so it stopped
/// counting, moved to the record of invalidated approvals, and the request went
/// back to `pending`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AccessRequestApprovalInvalidatedLog {
    pub approver_id: uuid::Uuid,

    pub organization_id: uuid::Uuid,

    pub request_id: uuid::Uuid,

    /// `at_decision` or `at_apply`: which re-check caught it.
    pub stage: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AccessRequestApprovalInvalidatedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        approver_id: uuid::Uuid,
        organization_id: uuid::Uuid,
        request_id: uuid::Uuid,
        stage: impl Into<String>,
    ) -> Self {
        Self {
            approver_id,
            organization_id,
            request_id,
            stage: stage.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AccessRequestApprovalInvalidatedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("approver_id")?;
        let field_1 = fields.required("organization_id")?;
        let field_2 = fields.required("request_id")?;
        let field_3 = fields.required("stage")?;
        let rest = fields.rest()?;
        Ok(Self {
            approver_id: field_0,
            organization_id: field_1,
            request_id: field_2,
            stage: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AccessRequestApprovalInvalidatedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("approver_id", &self.approver_id)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("request_id", &self.request_id)?;
        out.put("stage", &self.stage)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AccessRequestApprovalInvalidatedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AccessRequestApprovalInvalidatedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
