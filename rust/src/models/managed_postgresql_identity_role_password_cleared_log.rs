// this file is @generated

/// The platform removed a password from one of its own roles in a managed
/// PostgreSQL database: one it had not set there, on a
/// member's role or on the shared one of their level. PostgreSQL does not say
/// who set it, so the entry names the role only.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ManagedPostgresqlIdentityRolePasswordClearedLog {
    pub harbor_id: uuid::Uuid,

    pub managed_postgresql_id: uuid::Uuid,

    pub organization_id: uuid::Uuid,

    pub role_name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ManagedPostgresqlIdentityRolePasswordClearedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        harbor_id: uuid::Uuid,
        managed_postgresql_id: uuid::Uuid,
        organization_id: uuid::Uuid,
        role_name: impl Into<String>,
    ) -> Self {
        Self {
            harbor_id,
            managed_postgresql_id,
            organization_id,
            role_name: role_name.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ManagedPostgresqlIdentityRolePasswordClearedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("harbor_id")?;
        let field_1 = fields.required("managed_postgresql_id")?;
        let field_2 = fields.required("organization_id")?;
        let field_3 = fields.required("role_name")?;
        let rest = fields.rest()?;
        Ok(Self {
            harbor_id: field_0,
            managed_postgresql_id: field_1,
            organization_id: field_2,
            role_name: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ManagedPostgresqlIdentityRolePasswordClearedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("harbor_id", &self.harbor_id)?;
        out.put("managed_postgresql_id", &self.managed_postgresql_id)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("role_name", &self.role_name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ManagedPostgresqlIdentityRolePasswordClearedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ManagedPostgresqlIdentityRolePasswordClearedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
