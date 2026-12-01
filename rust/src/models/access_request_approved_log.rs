// this file is @generated

/// One approver approved a request. `approvals` of `required_approvals` are in.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AccessRequestApprovedLog {
    pub approvals: i32,

    /// `users.id` of the approver.
    pub approver_id: uuid::Uuid,

    pub organization_id: uuid::Uuid,

    pub request_id: uuid::Uuid,

    pub required_approvals: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AccessRequestApprovedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        approvals: i32,
        approver_id: uuid::Uuid,
        organization_id: uuid::Uuid,
        request_id: uuid::Uuid,
        required_approvals: i32,
    ) -> Self {
        Self {
            approvals,
            approver_id,
            organization_id,
            request_id,
            required_approvals,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AccessRequestApprovedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("approvals")?;
        let field_1 = fields.required("approver_id")?;
        let field_2 = fields.required("organization_id")?;
        let field_3 = fields.required("request_id")?;
        let field_4 = fields.required("required_approvals")?;
        let rest = fields.rest()?;
        Ok(Self {
            approvals: field_0,
            approver_id: field_1,
            organization_id: field_2,
            request_id: field_3,
            required_approvals: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AccessRequestApprovedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("approvals", &self.approvals)?;
        out.put("approver_id", &self.approver_id)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("request_id", &self.request_id)?;
        out.put("required_approvals", &self.required_approvals)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AccessRequestApprovedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AccessRequestApprovedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
