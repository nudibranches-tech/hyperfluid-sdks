// this file is @generated

/// The sponsor of a service account changed (ADR-0077 cycle 2, B18).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ServiceAccountSponsorChangedLog {
    /// `user:<id>` or `service_account:<id>` of whoever made the change.
    pub changed_by: String,

    pub organization_id: uuid::Uuid,

    /// The sponsor before, absent when the account had none.
    pub previous_sponsor_id: Option<uuid::Uuid>,

    /// Request-born grants of the account the new sponsor does not hold, which
    /// the change removed.
    pub removed_grants: i32,

    pub service_account_id: uuid::Uuid,

    /// The sponsor after.
    pub sponsor_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ServiceAccountSponsorChangedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        changed_by: impl Into<String>,
        organization_id: uuid::Uuid,
        removed_grants: i32,
        service_account_id: uuid::Uuid,
        sponsor_id: uuid::Uuid,
    ) -> Self {
        Self {
            changed_by: changed_by.into(),
            organization_id,
            previous_sponsor_id: None,
            removed_grants,
            service_account_id,
            sponsor_id,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ServiceAccountSponsorChangedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("changed_by")?;
        let field_1 = fields.required("organization_id")?;
        let field_2 = fields.optional("previous_sponsor_id")?;
        let field_3 = fields.required("removed_grants")?;
        let field_4 = fields.required("service_account_id")?;
        let field_5 = fields.required("sponsor_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            changed_by: field_0,
            organization_id: field_1,
            previous_sponsor_id: field_2,
            removed_grants: field_3,
            service_account_id: field_4,
            sponsor_id: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ServiceAccountSponsorChangedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("changed_by", &self.changed_by)?;
        out.put("organization_id", &self.organization_id)?;
        crate::models::codec::put_some(out, "previous_sponsor_id", &self.previous_sponsor_id)?;
        out.put("removed_grants", &self.removed_grants)?;
        out.put("service_account_id", &self.service_account_id)?;
        out.put("sponsor_id", &self.sponsor_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ServiceAccountSponsorChangedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ServiceAccountSponsorChangedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
