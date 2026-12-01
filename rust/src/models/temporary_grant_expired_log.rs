// this file is @generated

/// A temporary grant reached its end and was deleted. Enforcement stopped at
/// `expired_at` whether or not this record exists: every reader ignores an
/// expired row.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct TemporaryGrantExpiredLog {
    pub expired_at: chrono::DateTime<chrono::Utc>,

    pub grant_id: uuid::Uuid,

    pub organization_id: uuid::Uuid,

    pub permission_key: Option<String>,

    pub principal_id: uuid::Uuid,

    pub principal_type: String,

    /// The request that produced the grant, when it still exists.
    pub request_id: Option<uuid::Uuid>,

    pub role_id: Option<uuid::Uuid>,

    pub scope_path: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TemporaryGrantExpiredLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        expired_at: chrono::DateTime<chrono::Utc>,
        grant_id: uuid::Uuid,
        organization_id: uuid::Uuid,
        principal_id: uuid::Uuid,
        principal_type: impl Into<String>,
    ) -> Self {
        Self {
            expired_at,
            grant_id,
            organization_id,
            permission_key: None,
            principal_id,
            principal_type: principal_type.into(),
            request_id: None,
            role_id: None,
            scope_path: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for TemporaryGrantExpiredLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("expired_at")?;
        let field_1 = fields.required("grant_id")?;
        let field_2 = fields.required("organization_id")?;
        let field_3 = fields.optional("permission_key")?;
        let field_4 = fields.required("principal_id")?;
        let field_5 = fields.required("principal_type")?;
        let field_6 = fields.optional("request_id")?;
        let field_7 = fields.optional("role_id")?;
        let field_8 = fields.optional("scope_path")?;
        let rest = fields.rest()?;
        Ok(Self {
            expired_at: field_0,
            grant_id: field_1,
            organization_id: field_2,
            permission_key: field_3,
            principal_id: field_4,
            principal_type: field_5,
            request_id: field_6,
            role_id: field_7,
            scope_path: field_8,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for TemporaryGrantExpiredLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("expired_at", &self.expired_at)?;
        out.put("grant_id", &self.grant_id)?;
        out.put("organization_id", &self.organization_id)?;
        crate::models::codec::put_some(out, "permission_key", &self.permission_key)?;
        out.put("principal_id", &self.principal_id)?;
        out.put("principal_type", &self.principal_type)?;
        crate::models::codec::put_some(out, "request_id", &self.request_id)?;
        crate::models::codec::put_some(out, "role_id", &self.role_id)?;
        crate::models::codec::put_some(out, "scope_path", &self.scope_path)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for TemporaryGrantExpiredLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for TemporaryGrantExpiredLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
