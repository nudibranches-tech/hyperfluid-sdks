// this file is @generated

/// An approver put a request that failed to apply back in the queue of the
/// apply job. The apply that follows is audited on its own.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AccessRequestRetriedLog {
    pub organization_id: uuid::Uuid,

    pub request_id: uuid::Uuid,

    /// `users.id` of the approver who retried it; for a platform administrator,
    /// their Keycloak subject (the platform realm has no `users` row), nil only
    /// when the subject is not a UUID.
    pub retried_by: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AccessRequestRetriedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        organization_id: uuid::Uuid,
        request_id: uuid::Uuid,
        retried_by: uuid::Uuid,
    ) -> Self {
        Self {
            organization_id,
            request_id,
            retried_by,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AccessRequestRetriedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("organization_id")?;
        let field_1 = fields.required("request_id")?;
        let field_2 = fields.required("retried_by")?;
        let rest = fields.rest()?;
        Ok(Self {
            organization_id: field_0,
            request_id: field_1,
            retried_by: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AccessRequestRetriedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("organization_id", &self.organization_id)?;
        out.put("request_id", &self.request_id)?;
        out.put("retried_by", &self.retried_by)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AccessRequestRetriedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AccessRequestRetriedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
