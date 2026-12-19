// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct CreateApiKeyRequest {
    /// Data tags bound to the key (ADR-0098), for example `sante`: every call
    /// made with the key is served only by sites that meet what the tag
    /// requires. Each matches `^[a-z0-9][a-z0-9-]{0,31}$`, at most 8. Needs
    /// the `api_key:set_data_tags` permission (403 without it). Whether a tag
    /// exists is the gateway's to say: an unknown tag answers
    /// `400 unknown_data_tag` on the first call. Absent or empty: no tag.
    pub data_tags: Option<Option<Vec<String>>>,

    /// The lane (`interactive` or `batch`) the key's calls take when the call
    /// names none.
    pub default_lane: Option<Option<String>>,

    pub expires_in_days: Option<Option<i32>>,

    /// The environment (harbor) the key is bound to, for the LLM token budgets
    /// (ADR-0084 D14). It must belong to the organization, is fixed at creation,
    /// and is REQUIRED once the organization has an environment-scoped token
    /// budget: an unbound key would otherwise be a way out of it. Absent on an
    /// organization with no such budget: the key counts under the
    /// `unassigned` environment.
    pub harbor_id: Option<Option<uuid::Uuid>>,

    /// Optional per-key inference rate ceilings (ADR-0040) — how much of the
    /// organization's own rate this key may use. Absent = no key-level ceiling;
    /// the org's ceiling and the platform policy still apply.
    pub max_llm_rpm: Option<Option<i32>>,

    pub max_llm_tpm: Option<Option<i64>>,

    /// Tokens the key may count per calendar month. Same rules as
    /// `slot_tokens`.
    pub month_tokens: Option<Option<i64>>,

    pub name: String,

    /// Refuse the key outside the off-peak windows.
    pub off_peak_only: Option<Option<bool>>,

    /// A personal key acts for the user creating it: its traffic also counts
    /// against their user token budget. `false`: an organization key, for an
    /// application, limited on its own, which needs
    /// `api_key:create_organization_key`. Absent: personal for a user, organization
    /// for a service account (which cannot hold a personal key).
    pub personal: Option<Option<bool>>,

    pub scopes: Option<Vec<String>>,

    /// Tokens an organization key may count per 2h slot, stored as the
    /// organization's own `api_key` budget (ADR-0084). Positive, not above the
    /// contract, its environment's budget nor the organization budget. Refused
    /// on a personal key, which draws on its owner's user limit.
    pub slot_tokens: Option<Option<i64>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateApiKeyRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>) -> Self {
        Self {
            data_tags: None,
            default_lane: None,
            expires_in_days: None,
            harbor_id: None,
            max_llm_rpm: None,
            max_llm_tpm: None,
            month_tokens: None,
            name: name.into(),
            off_peak_only: None,
            personal: None,
            scopes: None,
            slot_tokens: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `data_tags`.
    #[must_use]
    pub fn data_tags(mut self, data_tags: impl Into<Vec<String>>) -> Self {
        self.data_tags = Some(Some(data_tags.into()));
        self
    }

    /// Sends `data_tags` as `null`, clearing it.
    #[must_use]
    pub fn clear_data_tags(mut self) -> Self {
        self.data_tags = Some(None);
        self
    }

    /// Sets `default_lane`.
    #[must_use]
    pub fn default_lane(mut self, default_lane: impl Into<String>) -> Self {
        self.default_lane = Some(Some(default_lane.into()));
        self
    }

    /// Sends `default_lane` as `null`, clearing it.
    #[must_use]
    pub fn clear_default_lane(mut self) -> Self {
        self.default_lane = Some(None);
        self
    }

    /// Sets `expires_in_days`.
    #[must_use]
    pub fn expires_in_days(mut self, expires_in_days: impl Into<i32>) -> Self {
        self.expires_in_days = Some(Some(expires_in_days.into()));
        self
    }

    /// Sends `expires_in_days` as `null`, clearing it.
    #[must_use]
    pub fn clear_expires_in_days(mut self) -> Self {
        self.expires_in_days = Some(None);
        self
    }

    /// Sets `harbor_id`.
    #[must_use]
    pub fn harbor_id(mut self, harbor_id: impl Into<uuid::Uuid>) -> Self {
        self.harbor_id = Some(Some(harbor_id.into()));
        self
    }

    /// Sends `harbor_id` as `null`, clearing it.
    #[must_use]
    pub fn clear_harbor_id(mut self) -> Self {
        self.harbor_id = Some(None);
        self
    }

    /// Sets `max_llm_rpm`.
    #[must_use]
    pub fn max_llm_rpm(mut self, max_llm_rpm: impl Into<i32>) -> Self {
        self.max_llm_rpm = Some(Some(max_llm_rpm.into()));
        self
    }

    /// Sends `max_llm_rpm` as `null`, clearing it.
    #[must_use]
    pub fn clear_max_llm_rpm(mut self) -> Self {
        self.max_llm_rpm = Some(None);
        self
    }

    /// Sets `max_llm_tpm`.
    #[must_use]
    pub fn max_llm_tpm(mut self, max_llm_tpm: impl Into<i64>) -> Self {
        self.max_llm_tpm = Some(Some(max_llm_tpm.into()));
        self
    }

    /// Sends `max_llm_tpm` as `null`, clearing it.
    #[must_use]
    pub fn clear_max_llm_tpm(mut self) -> Self {
        self.max_llm_tpm = Some(None);
        self
    }

    /// Sets `month_tokens`.
    #[must_use]
    pub fn month_tokens(mut self, month_tokens: impl Into<i64>) -> Self {
        self.month_tokens = Some(Some(month_tokens.into()));
        self
    }

    /// Sends `month_tokens` as `null`, clearing it.
    #[must_use]
    pub fn clear_month_tokens(mut self) -> Self {
        self.month_tokens = Some(None);
        self
    }

    /// Sets `off_peak_only`.
    #[must_use]
    pub fn off_peak_only(mut self, off_peak_only: impl Into<bool>) -> Self {
        self.off_peak_only = Some(Some(off_peak_only.into()));
        self
    }

    /// Sends `off_peak_only` as `null`, clearing it.
    #[must_use]
    pub fn clear_off_peak_only(mut self) -> Self {
        self.off_peak_only = Some(None);
        self
    }

    /// Sets `personal`.
    #[must_use]
    pub fn personal(mut self, personal: impl Into<bool>) -> Self {
        self.personal = Some(Some(personal.into()));
        self
    }

    /// Sends `personal` as `null`, clearing it.
    #[must_use]
    pub fn clear_personal(mut self) -> Self {
        self.personal = Some(None);
        self
    }

    /// Sets `scopes`.
    #[must_use]
    pub fn scopes(mut self, scopes: impl Into<Vec<String>>) -> Self {
        self.scopes = Some(scopes.into());
        self
    }

    /// Sets `slot_tokens`.
    #[must_use]
    pub fn slot_tokens(mut self, slot_tokens: impl Into<i64>) -> Self {
        self.slot_tokens = Some(Some(slot_tokens.into()));
        self
    }

    /// Sends `slot_tokens` as `null`, clearing it.
    #[must_use]
    pub fn clear_slot_tokens(mut self) -> Self {
        self.slot_tokens = Some(None);
        self
    }
}

impl crate::models::codec::Decode for CreateApiKeyRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("data_tags")?;
        let field_1 = fields.nullable("default_lane")?;
        let field_2 = fields.nullable("expires_in_days")?;
        let field_3 = fields.nullable("harbor_id")?;
        let field_4 = fields.nullable("max_llm_rpm")?;
        let field_5 = fields.nullable("max_llm_tpm")?;
        let field_6 = fields.nullable("month_tokens")?;
        let field_7 = fields.required("name")?;
        let field_8 = fields.nullable("off_peak_only")?;
        let field_9 = fields.nullable("personal")?;
        let field_10 = fields.optional("scopes")?;
        let field_11 = fields.nullable("slot_tokens")?;
        let rest = fields.rest()?;
        Ok(Self {
            data_tags: field_0,
            default_lane: field_1,
            expires_in_days: field_2,
            harbor_id: field_3,
            max_llm_rpm: field_4,
            max_llm_tpm: field_5,
            month_tokens: field_6,
            name: field_7,
            off_peak_only: field_8,
            personal: field_9,
            scopes: field_10,
            slot_tokens: field_11,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateApiKeyRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "data_tags", &self.data_tags)?;
        crate::models::codec::put_some(out, "default_lane", &self.default_lane)?;
        crate::models::codec::put_some(out, "expires_in_days", &self.expires_in_days)?;
        crate::models::codec::put_some(out, "harbor_id", &self.harbor_id)?;
        crate::models::codec::put_some(out, "max_llm_rpm", &self.max_llm_rpm)?;
        crate::models::codec::put_some(out, "max_llm_tpm", &self.max_llm_tpm)?;
        crate::models::codec::put_some(out, "month_tokens", &self.month_tokens)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "off_peak_only", &self.off_peak_only)?;
        crate::models::codec::put_some(out, "personal", &self.personal)?;
        crate::models::codec::put_some(out, "scopes", &self.scopes)?;
        crate::models::codec::put_some(out, "slot_tokens", &self.slot_tokens)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateApiKeyRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateApiKeyRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
