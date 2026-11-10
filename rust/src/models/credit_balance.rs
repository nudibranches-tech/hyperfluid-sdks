// this file is @generated

/// What an organization holds right now.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CreditBalance {
    /// May be negative: calls settle after admission, and a settlement refused
    /// for want of balance would be a debit we simply lost. The gateway refuses
    /// at zero; the ledger records what actually happened.
    pub balance_micro_credits: i64,

    pub lifetime_granted_micro_credits: i64,

    pub organization_id: uuid::Uuid,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreditBalance {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        balance_micro_credits: i64,
        lifetime_granted_micro_credits: i64,
        organization_id: uuid::Uuid,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            balance_micro_credits,
            lifetime_granted_micro_credits,
            organization_id,
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CreditBalance {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("balance_micro_credits")?;
        let field_1 = fields.required("lifetime_granted_micro_credits")?;
        let field_2 = fields.required("organization_id")?;
        let field_3 = fields.required("updated_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            balance_micro_credits: field_0,
            lifetime_granted_micro_credits: field_1,
            organization_id: field_2,
            updated_at: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreditBalance {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("balance_micro_credits", &self.balance_micro_credits)?;
        out.put(
            "lifetime_granted_micro_credits",
            &self.lifetime_granted_micro_credits,
        )?;
        out.put("organization_id", &self.organization_id)?;
        out.put("updated_at", &self.updated_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreditBalance {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreditBalance {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
