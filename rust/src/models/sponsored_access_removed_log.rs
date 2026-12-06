// this file is @generated

/// A request-born grant of a service account was removed because its sponsor
/// does not hold the access it gives (ADR-0077 cycle 2, B18).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SponsoredAccessRemovedLog {
    pub grant_ids: Vec<uuid::Uuid>,

    pub organization_id: uuid::Uuid,

    /// `sponsor_changed`: the new sponsor does not hold it. `sponsor_no_longer_holds`:
    /// the sponsor lost it. `sponsor_gone`: the sponsor left and the access is sensitive.
    /// `sponsor_gone_grace_over`: the sponsor left and 14 days went by.
    pub reason: String,

    pub service_account_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SponsoredAccessRemovedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        grant_ids: Vec<uuid::Uuid>,
        organization_id: uuid::Uuid,
        reason: impl Into<String>,
        service_account_id: uuid::Uuid,
    ) -> Self {
        Self {
            grant_ids,
            organization_id,
            reason: reason.into(),
            service_account_id,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SponsoredAccessRemovedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("grant_ids")?;
        let field_1 = fields.required("organization_id")?;
        let field_2 = fields.required("reason")?;
        let field_3 = fields.required("service_account_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            grant_ids: field_0,
            organization_id: field_1,
            reason: field_2,
            service_account_id: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SponsoredAccessRemovedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("grant_ids", &self.grant_ids)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("reason", &self.reason)?;
        out.put("service_account_id", &self.service_account_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SponsoredAccessRemovedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SponsoredAccessRemovedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
