// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ApiKeyResponse {
    pub created_at: chrono::DateTime<chrono::Utc>,

    /// The Keycloak subject of the member who created the key. Only the
    /// creator may ask for a higher limit on it (ADR-0077,
    /// `API_KEY_NOT_OWNED`), so the console compares it with the reader's.
    pub created_by: uuid::Uuid,

    /// The data tags bound to the key at creation (ADR-0098). Fixed for the
    /// life of the key.
    pub data_tags: Option<Vec<String>>,

    /// The lane (`interactive` or `batch`) the key's calls take when the call
    /// names none.
    pub default_lane: Option<String>,

    /// What the gateway enforces: the tighter of the two above, per axis.
    pub effective_max_llm_rpm: Option<i32>,

    pub effective_max_llm_tpm: Option<i64>,

    pub expires_at: Option<chrono::DateTime<chrono::Utc>>,

    /// The environment the key is bound to (ADR-0084 D14). Absent: the key
    /// counts under the `unassigned` environment.
    pub harbor_id: Option<uuid::Uuid>,

    pub id: uuid::Uuid,

    pub key_prefix: String,

    pub last_used_at: Option<chrono::DateTime<chrono::Utc>>,

    /// The platform minted this key and finds it again by its name (a
    /// workstation's, an agent's, a pipeline's...): the name cannot be changed.
    pub managed: Option<bool>,

    /// This organization's own ceilings for this key (ADR-0040), editable here.
    pub max_llm_rpm: Option<i32>,

    pub max_llm_tpm: Option<i64>,

    /// The organization's own month budget on this key, in counted tokens.
    pub month_tokens: Option<i64>,

    pub name: String,

    /// The key is refused outside the off-peak windows. The key's own flag: a
    /// pipeline's restriction, which a tenant cannot change, is not shown here.
    pub off_peak_only: Option<bool>,

    /// The creator's name on the organization listing; `None` there when no
    /// member of the organization holds that subject or has a name, and on
    /// every other response.
    pub owner_name: Option<String>,

    /// A personal key acts for its creator: its traffic also counts against
    /// their user token budget. An organization key is limited on its own.
    pub personal: Option<bool>,

    /// The platform admin's cap on this key. Read-only for the tenant, and
    /// shown rather than hidden: a key silently capped below what its owner
    /// set would produce refusals nobody in the org could explain.
    pub platform_max_llm_rpm: Option<i32>,

    pub platform_max_llm_tpm: Option<i64>,

    pub scopes: Vec<String>,

    /// The organization's own slot budget on this key, in counted tokens.
    pub slot_tokens: Option<i64>,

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
            data_tags: None,
            default_lane: None,
            effective_max_llm_rpm: None,
            effective_max_llm_tpm: None,
            expires_at: None,
            harbor_id: None,
            id,
            key_prefix: key_prefix.into(),
            last_used_at: None,
            managed: None,
            max_llm_rpm: None,
            max_llm_tpm: None,
            month_tokens: None,
            name: name.into(),
            off_peak_only: None,
            owner_name: None,
            personal: None,
            platform_max_llm_rpm: None,
            platform_max_llm_tpm: None,
            scopes,
            slot_tokens: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ApiKeyResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("created_at")?;
        let field_1 = fields.required("created_by")?;
        let field_2 = fields.optional("data_tags")?;
        let field_3 = fields.optional("default_lane")?;
        let field_4 = fields.optional("effective_max_llm_rpm")?;
        let field_5 = fields.optional("effective_max_llm_tpm")?;
        let field_6 = fields.optional("expires_at")?;
        let field_7 = fields.optional("harbor_id")?;
        let field_8 = fields.required("id")?;
        let field_9 = fields.required("key_prefix")?;
        let field_10 = fields.optional("last_used_at")?;
        let field_11 = fields.optional("managed")?;
        let field_12 = fields.optional("max_llm_rpm")?;
        let field_13 = fields.optional("max_llm_tpm")?;
        let field_14 = fields.optional("month_tokens")?;
        let field_15 = fields.required("name")?;
        let field_16 = fields.optional("off_peak_only")?;
        let field_17 = fields.optional("owner_name")?;
        let field_18 = fields.optional("personal")?;
        let field_19 = fields.optional("platform_max_llm_rpm")?;
        let field_20 = fields.optional("platform_max_llm_tpm")?;
        let field_21 = fields.required("scopes")?;
        let field_22 = fields.optional("slot_tokens")?;
        let rest = fields.rest()?;
        Ok(Self {
            created_at: field_0,
            created_by: field_1,
            data_tags: field_2,
            default_lane: field_3,
            effective_max_llm_rpm: field_4,
            effective_max_llm_tpm: field_5,
            expires_at: field_6,
            harbor_id: field_7,
            id: field_8,
            key_prefix: field_9,
            last_used_at: field_10,
            managed: field_11,
            max_llm_rpm: field_12,
            max_llm_tpm: field_13,
            month_tokens: field_14,
            name: field_15,
            off_peak_only: field_16,
            owner_name: field_17,
            personal: field_18,
            platform_max_llm_rpm: field_19,
            platform_max_llm_tpm: field_20,
            scopes: field_21,
            slot_tokens: field_22,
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
        crate::models::codec::put_some(out, "data_tags", &self.data_tags)?;
        crate::models::codec::put_some(out, "default_lane", &self.default_lane)?;
        crate::models::codec::put_some(out, "effective_max_llm_rpm", &self.effective_max_llm_rpm)?;
        crate::models::codec::put_some(out, "effective_max_llm_tpm", &self.effective_max_llm_tpm)?;
        crate::models::codec::put_some(out, "expires_at", &self.expires_at)?;
        crate::models::codec::put_some(out, "harbor_id", &self.harbor_id)?;
        out.put("id", &self.id)?;
        out.put("key_prefix", &self.key_prefix)?;
        crate::models::codec::put_some(out, "last_used_at", &self.last_used_at)?;
        crate::models::codec::put_some(out, "managed", &self.managed)?;
        crate::models::codec::put_some(out, "max_llm_rpm", &self.max_llm_rpm)?;
        crate::models::codec::put_some(out, "max_llm_tpm", &self.max_llm_tpm)?;
        crate::models::codec::put_some(out, "month_tokens", &self.month_tokens)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "off_peak_only", &self.off_peak_only)?;
        crate::models::codec::put_some(out, "owner_name", &self.owner_name)?;
        crate::models::codec::put_some(out, "personal", &self.personal)?;
        crate::models::codec::put_some(out, "platform_max_llm_rpm", &self.platform_max_llm_rpm)?;
        crate::models::codec::put_some(out, "platform_max_llm_tpm", &self.platform_max_llm_tpm)?;
        out.put("scopes", &self.scopes)?;
        crate::models::codec::put_some(out, "slot_tokens", &self.slot_tokens)?;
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
