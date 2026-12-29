// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ManagedPostgresqlIdentityLoginLog {
    /// The member's validated identity subject, the same value as the entry's `oauth_id`.
    pub actor: uuid::Uuid,

    pub harbor_id: uuid::Uuid,

    /// `viewer` or `editor` when they enrolled; `null` when they left.
    pub level: Option<String>,

    pub managed_postgresql_id: uuid::Uuid,

    pub organization_id: uuid::Uuid,

    /// The database role, which the database's log names.
    pub role_name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ManagedPostgresqlIdentityLoginLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        actor: uuid::Uuid,
        harbor_id: uuid::Uuid,
        managed_postgresql_id: uuid::Uuid,
        organization_id: uuid::Uuid,
        role_name: impl Into<String>,
    ) -> Self {
        Self {
            actor,
            harbor_id,
            level: None,
            managed_postgresql_id,
            organization_id,
            role_name: role_name.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ManagedPostgresqlIdentityLoginLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("actor")?;
        let field_1 = fields.required("harbor_id")?;
        let field_2 = fields.optional("level")?;
        let field_3 = fields.required("managed_postgresql_id")?;
        let field_4 = fields.required("organization_id")?;
        let field_5 = fields.required("role_name")?;
        let rest = fields.rest()?;
        Ok(Self {
            actor: field_0,
            harbor_id: field_1,
            level: field_2,
            managed_postgresql_id: field_3,
            organization_id: field_4,
            role_name: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ManagedPostgresqlIdentityLoginLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("actor", &self.actor)?;
        out.put("harbor_id", &self.harbor_id)?;
        crate::models::codec::put_some(out, "level", &self.level)?;
        out.put("managed_postgresql_id", &self.managed_postgresql_id)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("role_name", &self.role_name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ManagedPostgresqlIdentityLoginLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ManagedPostgresqlIdentityLoginLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
