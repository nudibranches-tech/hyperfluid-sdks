// this file is @generated

/// An approver approved a request for less than was asked (ADR-0077 cycle 2,
/// D-C2-3). The value now applied is the narrower one; the approvals given for
/// the wider ask stopped counting and moved to the record of invalidated
/// approvals, and the narrowing approver's is the first for the narrower value.
/// The approver's comment is free text and is not copied here.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AccessRequestNarrowedLog {
    pub approvals: i32,

    /// What was asked, in one line.
    pub asked_summary: String,

    /// Ids of the approvals that stopped counting.
    pub cleared_approval_ids: Vec<uuid::Uuid>,

    /// `users.id` of the approver who narrowed it.
    pub narrowed_by: uuid::Uuid,

    /// What is applied now, in one line.
    pub narrowed_summary: String,

    pub organization_id: uuid::Uuid,

    pub request_id: uuid::Uuid,

    pub required_approvals: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AccessRequestNarrowedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        approvals: i32,
        asked_summary: impl Into<String>,
        cleared_approval_ids: Vec<uuid::Uuid>,
        narrowed_by: uuid::Uuid,
        narrowed_summary: impl Into<String>,
        organization_id: uuid::Uuid,
        request_id: uuid::Uuid,
        required_approvals: i32,
    ) -> Self {
        Self {
            approvals,
            asked_summary: asked_summary.into(),
            cleared_approval_ids,
            narrowed_by,
            narrowed_summary: narrowed_summary.into(),
            organization_id,
            request_id,
            required_approvals,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AccessRequestNarrowedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("approvals")?;
        let field_1 = fields.required("asked_summary")?;
        let field_2 = fields.required("cleared_approval_ids")?;
        let field_3 = fields.required("narrowed_by")?;
        let field_4 = fields.required("narrowed_summary")?;
        let field_5 = fields.required("organization_id")?;
        let field_6 = fields.required("request_id")?;
        let field_7 = fields.required("required_approvals")?;
        let rest = fields.rest()?;
        Ok(Self {
            approvals: field_0,
            asked_summary: field_1,
            cleared_approval_ids: field_2,
            narrowed_by: field_3,
            narrowed_summary: field_4,
            organization_id: field_5,
            request_id: field_6,
            required_approvals: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AccessRequestNarrowedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("approvals", &self.approvals)?;
        out.put("asked_summary", &self.asked_summary)?;
        out.put("cleared_approval_ids", &self.cleared_approval_ids)?;
        out.put("narrowed_by", &self.narrowed_by)?;
        out.put("narrowed_summary", &self.narrowed_summary)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("request_id", &self.request_id)?;
        out.put("required_approvals", &self.required_approvals)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AccessRequestNarrowedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AccessRequestNarrowedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
