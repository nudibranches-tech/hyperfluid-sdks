// this file is @generated

/// Response for a context provider.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ContextProviderResponse {
    pub created_at: chrono::DateTime<chrono::Utc>,

    pub enabled: bool,

    pub id: uuid::Uuid,

    pub last_sync_at: Option<chrono::DateTime<chrono::Utc>>,

    pub last_sync_error: Option<String>,

    pub last_sync_status: Option<String>,

    pub last_sync_user_count: Option<i32>,

    pub name: String,

    pub organization_id: uuid::Uuid,

    pub provider_type: String,

    pub sync_interval_seconds: i32,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ContextProviderResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        enabled: bool,
        id: uuid::Uuid,
        name: impl Into<String>,
        organization_id: uuid::Uuid,
        provider_type: impl Into<String>,
        sync_interval_seconds: i32,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            created_at,
            enabled,
            id,
            last_sync_at: None,
            last_sync_error: None,
            last_sync_status: None,
            last_sync_user_count: None,
            name: name.into(),
            organization_id,
            provider_type: provider_type.into(),
            sync_interval_seconds,
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ContextProviderResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("created_at")?;
        let field_1 = fields.required("enabled")?;
        let field_2 = fields.required("id")?;
        let field_3 = fields.optional("last_sync_at")?;
        let field_4 = fields.optional("last_sync_error")?;
        let field_5 = fields.optional("last_sync_status")?;
        let field_6 = fields.optional("last_sync_user_count")?;
        let field_7 = fields.required("name")?;
        let field_8 = fields.required("organization_id")?;
        let field_9 = fields.required("provider_type")?;
        let field_10 = fields.required("sync_interval_seconds")?;
        let field_11 = fields.required("updated_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            created_at: field_0,
            enabled: field_1,
            id: field_2,
            last_sync_at: field_3,
            last_sync_error: field_4,
            last_sync_status: field_5,
            last_sync_user_count: field_6,
            name: field_7,
            organization_id: field_8,
            provider_type: field_9,
            sync_interval_seconds: field_10,
            updated_at: field_11,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ContextProviderResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("created_at", &self.created_at)?;
        out.put("enabled", &self.enabled)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "last_sync_at", &self.last_sync_at)?;
        crate::models::codec::put_some(out, "last_sync_error", &self.last_sync_error)?;
        crate::models::codec::put_some(out, "last_sync_status", &self.last_sync_status)?;
        crate::models::codec::put_some(out, "last_sync_user_count", &self.last_sync_user_count)?;
        out.put("name", &self.name)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("provider_type", &self.provider_type)?;
        out.put("sync_interval_seconds", &self.sync_interval_seconds)?;
        out.put("updated_at", &self.updated_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ContextProviderResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ContextProviderResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
