// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ApiKeyResponse {
    pub created_at: chrono::DateTime<chrono::Utc>,

    /// The Keycloak subject of the member who created the key. Only the
    /// creator may ask for a higher limit on it (ADR-0077,
    /// `API_KEY_NOT_OWNED`), so the console compares it with the reader's.
    pub created_by: uuid::Uuid,

    /// What the gateway enforces: the tighter of the two above, per axis.
    pub effective_max_llm_rpm: Option<i32>,

    pub effective_max_llm_tpm: Option<i64>,

    pub expires_at: Option<chrono::DateTime<chrono::Utc>>,

    pub id: uuid::Uuid,

    pub key_prefix: String,

    pub last_used_at: Option<chrono::DateTime<chrono::Utc>>,

    /// This organization's own ceilings for this key (ADR-0040), editable here.
    pub max_llm_rpm: Option<i32>,

    pub max_llm_tpm: Option<i64>,

    pub name: String,

    /// The platform admin's cap on this key. Read-only for the tenant, and
    /// shown rather than hidden: a key silently capped below what its owner
    /// set would produce refusals nobody in the org could explain.
    pub platform_max_llm_rpm: Option<i32>,

    pub platform_max_llm_tpm: Option<i64>,

    pub scopes: Vec<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ApiKeyResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        created_by: uuid::Uuid,
        id: uuid::Uuid,
        key_prefix: impl Into<String>,
        name: impl Into<String>,
        scopes: Vec<String>,
    ) -> Self {
        Self {
            created_at,
            created_by,
            effective_max_llm_rpm: None,
            effective_max_llm_tpm: None,
            expires_at: None,
            id,
            key_prefix: key_prefix.into(),
            last_used_at: None,
            max_llm_rpm: None,
            max_llm_tpm: None,
            name: name.into(),
            platform_max_llm_rpm: None,
            platform_max_llm_tpm: None,
            scopes,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ApiKeyResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("created_at")?;
        let field_1 = fields.required("created_by")?;
        let field_2 = fields.optional("effective_max_llm_rpm")?;
        let field_3 = fields.optional("effective_max_llm_tpm")?;
        let field_4 = fields.optional("expires_at")?;
        let field_5 = fields.required("id")?;
        let field_6 = fields.required("key_prefix")?;
        let field_7 = fields.optional("last_used_at")?;
        let field_8 = fields.optional("max_llm_rpm")?;
        let field_9 = fields.optional("max_llm_tpm")?;
        let field_10 = fields.required("name")?;
        let field_11 = fields.optional("platform_max_llm_rpm")?;
        let field_12 = fields.optional("platform_max_llm_tpm")?;
        let field_13 = fields.required("scopes")?;
        let rest = fields.rest()?;
        Ok(Self {
            created_at: field_0,
            created_by: field_1,
            effective_max_llm_rpm: field_2,
            effective_max_llm_tpm: field_3,
            expires_at: field_4,
            id: field_5,
            key_prefix: field_6,
            last_used_at: field_7,
            max_llm_rpm: field_8,
            max_llm_tpm: field_9,
            name: field_10,
            platform_max_llm_rpm: field_11,
            platform_max_llm_tpm: field_12,
            scopes: field_13,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ApiKeyResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("created_at", &self.created_at)?;
        out.put("created_by", &self.created_by)?;
        crate::models::codec::put_some(out, "effective_max_llm_rpm", &self.effective_max_llm_rpm)?;
        crate::models::codec::put_some(out, "effective_max_llm_tpm", &self.effective_max_llm_tpm)?;
        crate::models::codec::put_some(out, "expires_at", &self.expires_at)?;
        out.put("id", &self.id)?;
        out.put("key_prefix", &self.key_prefix)?;
        crate::models::codec::put_some(out, "last_used_at", &self.last_used_at)?;
        crate::models::codec::put_some(out, "max_llm_rpm", &self.max_llm_rpm)?;
        crate::models::codec::put_some(out, "max_llm_tpm", &self.max_llm_tpm)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "platform_max_llm_rpm", &self.platform_max_llm_rpm)?;
        crate::models::codec::put_some(out, "platform_max_llm_tpm", &self.platform_max_llm_tpm)?;
        out.put("scopes", &self.scopes)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ApiKeyResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ApiKeyResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
