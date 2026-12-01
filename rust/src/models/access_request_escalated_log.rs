// this file is @generated

/// An access request that a platform decision is needed for (a product, a
/// quota, a key limit above the platform ceiling) collected the organization's
/// endorsements and went to the platform team.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AccessRequestEscalatedLog {
    /// Organization endorsements recorded when it escalated.
    pub endorsements: i32,

    pub organization_id: uuid::Uuid,

    pub request_id: uuid::Uuid,

    /// Endorsements the rule asked for.
    pub required_approvals: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AccessRequestEscalatedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        endorsements: i32,
        organization_id: uuid::Uuid,
        request_id: uuid::Uuid,
        required_approvals: i32,
    ) -> Self {
        Self {
            endorsements,
            organization_id,
            request_id,
            required_approvals,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AccessRequestEscalatedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("endorsements")?;
        let field_1 = fields.required("organization_id")?;
        let field_2 = fields.required("request_id")?;
        let field_3 = fields.required("required_approvals")?;
        let rest = fields.rest()?;
        Ok(Self {
            endorsements: field_0,
            organization_id: field_1,
            request_id: field_2,
            required_approvals: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AccessRequestEscalatedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("endorsements", &self.endorsements)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("request_id", &self.request_id)?;
        out.put("required_approvals", &self.required_approvals)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AccessRequestEscalatedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AccessRequestEscalatedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
