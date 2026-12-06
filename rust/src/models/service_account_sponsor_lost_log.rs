// this file is @generated

/// The sponsor of a service account is gone (no user, no longer a member) or no
/// longer holds `service_account:update` on it (ADR-0077 cycle 2, B20). One
/// record per account, when the sponsor watch first notices.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ServiceAccountSponsorLostLog {
    pub organization_id: uuid::Uuid,

    /// `no_sponsor`, `left_organization` or `cannot_update_account`.
    pub reason: String,

    pub service_account_id: uuid::Uuid,

    /// The sponsor who was lost; absent when the user row is gone.
    pub sponsor_id: Option<uuid::Uuid>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ServiceAccountSponsorLostLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        organization_id: uuid::Uuid,
        reason: impl Into<String>,
        service_account_id: uuid::Uuid,
    ) -> Self {
        Self {
            organization_id,
            reason: reason.into(),
            service_account_id,
            sponsor_id: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ServiceAccountSponsorLostLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("organization_id")?;
        let field_1 = fields.required("reason")?;
        let field_2 = fields.required("service_account_id")?;
        let field_3 = fields.optional("sponsor_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            organization_id: field_0,
            reason: field_1,
            service_account_id: field_2,
            sponsor_id: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ServiceAccountSponsorLostLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("organization_id", &self.organization_id)?;
        out.put("reason", &self.reason)?;
        out.put("service_account_id", &self.service_account_id)?;
        crate::models::codec::put_some(out, "sponsor_id", &self.sponsor_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ServiceAccountSponsorLostLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ServiceAccountSponsorLostLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
