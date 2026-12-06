// this file is @generated

/// The requester replaced an open request with a new one (ADR-0077 cycle 2,
/// B10). The old request is closed `cancelled`; nothing approved on it carries
/// over. Reasons are free text and are not copied here.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AccessRequestReplacedLog {
    /// Approvals the old request had when it was closed.
    pub approvals_discarded: i32,

    /// What the new request asks, in one line.
    pub new_summary: String,

    /// What the old request asked, in one line.
    pub old_summary: String,

    pub organization_id: uuid::Uuid,

    /// The request that took its place.
    pub replaced_by: uuid::Uuid,

    /// The request that was closed.
    pub request_id: uuid::Uuid,

    pub requester_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AccessRequestReplacedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        approvals_discarded: i32,
        new_summary: impl Into<String>,
        old_summary: impl Into<String>,
        organization_id: uuid::Uuid,
        replaced_by: uuid::Uuid,
        request_id: uuid::Uuid,
        requester_id: uuid::Uuid,
    ) -> Self {
        Self {
            approvals_discarded,
            new_summary: new_summary.into(),
            old_summary: old_summary.into(),
            organization_id,
            replaced_by,
            request_id,
            requester_id,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AccessRequestReplacedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("approvals_discarded")?;
        let field_1 = fields.required("new_summary")?;
        let field_2 = fields.required("old_summary")?;
        let field_3 = fields.required("organization_id")?;
        let field_4 = fields.required("replaced_by")?;
        let field_5 = fields.required("request_id")?;
        let field_6 = fields.required("requester_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            approvals_discarded: field_0,
            new_summary: field_1,
            old_summary: field_2,
            organization_id: field_3,
            replaced_by: field_4,
            request_id: field_5,
            requester_id: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AccessRequestReplacedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("approvals_discarded", &self.approvals_discarded)?;
        out.put("new_summary", &self.new_summary)?;
        out.put("old_summary", &self.old_summary)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("replaced_by", &self.replaced_by)?;
        out.put("request_id", &self.request_id)?;
        out.put("requester_id", &self.requester_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AccessRequestReplacedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AccessRequestReplacedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
