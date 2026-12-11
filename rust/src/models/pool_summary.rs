// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PoolSummary {
    pub failed_sign_ins_24h: i64,

    pub monthly_active_users: i64,

    pub passkey_sign_ins_24h: i64,

    pub sign_ins_24h: i64,

    pub users: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PoolSummary {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        failed_sign_ins_24h: i64,
        monthly_active_users: i64,
        passkey_sign_ins_24h: i64,
        sign_ins_24h: i64,
        users: i64,
    ) -> Self {
        Self {
            failed_sign_ins_24h,
            monthly_active_users,
            passkey_sign_ins_24h,
            sign_ins_24h,
            users,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PoolSummary {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("failed_sign_ins_24h")?;
        let field_1 = fields.required("monthly_active_users")?;
        let field_2 = fields.required("passkey_sign_ins_24h")?;
        let field_3 = fields.required("sign_ins_24h")?;
        let field_4 = fields.required("users")?;
        let rest = fields.rest()?;
        Ok(Self {
            failed_sign_ins_24h: field_0,
            monthly_active_users: field_1,
            passkey_sign_ins_24h: field_2,
            sign_ins_24h: field_3,
            users: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PoolSummary {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("failed_sign_ins_24h", &self.failed_sign_ins_24h)?;
        out.put("monthly_active_users", &self.monthly_active_users)?;
        out.put("passkey_sign_ins_24h", &self.passkey_sign_ins_24h)?;
        out.put("sign_ins_24h", &self.sign_ins_24h)?;
        out.put("users", &self.users)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PoolSummary {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PoolSummary {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
