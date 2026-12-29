// this file is @generated

/// Change a key. Every field follows one rule: omitted = unchanged, `null` =
/// removed, a value = set. The two rate ceilings move independently: sending
/// one leaves the other as it is.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct UpdateApiKeyRequest {
    /// The lane (`interactive` or `batch`) the key's calls take when the call
    /// names none.
    pub default_lane: Option<Option<String>>,

    /// This organization's own requests-per-minute ceiling for the key.
    pub max_llm_rpm: Option<Option<i32>>,

    /// This organization's own tokens-per-minute ceiling for the key.
    pub max_llm_tpm: Option<Option<i64>>,

    /// Tokens this key may count per calendar month. Same rules as
    /// `slot_tokens`.
    pub month_tokens: Option<Option<i64>>,

    /// The new name. A key cannot lose its name: `null` is refused (400), and
    /// so is a name reserved for keys the platform manages. A key the platform
    /// manages (`managed` on the key) cannot be renamed (409).
    pub name: Option<Option<String>>,

    /// Refuse the key outside the off-peak windows. A flag has no "removed"
    /// state: `null` reads as omitted.
    pub off_peak_only: Option<Option<bool>>,

    /// What the key may call, replacing the whole list: `model:*` or
    /// `model:<name>` for models, `mcp:<server>` or `mcp:<server>/<tool>` for
    /// tool servers. A key cannot have none: `null` and an empty list are
    /// refused (400). Every tool server named needs `mcp_server:invoke` on it
    /// (403 without it). Refused for a managed key (409), like `name`.
    pub scopes: Option<Option<Vec<String>>>,

    /// Tokens this organization key may count per 2h slot, stored as the
    /// organization's own `api_key` budget. Same rules as on creation; `null`
    /// removes it, on a personal key too.
    pub slot_tokens: Option<Option<i64>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateApiKeyRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            default_lane: None,
            max_llm_rpm: None,
            max_llm_tpm: None,
            month_tokens: None,
            name: None,
            off_peak_only: None,
            scopes: None,
            slot_tokens: None,
            extra: serde_json::Map::new(),
        }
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

    /// Sets `name`.
    #[must_use]
    pub fn name(mut self, name: impl Into<String>) -> Self {
        self.name = Some(Some(name.into()));
        self
    }

    /// Sends `name` as `null`, clearing it.
    #[must_use]
    pub fn clear_name(mut self) -> Self {
        self.name = Some(None);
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

    /// Sets `scopes`.
    #[must_use]
    pub fn scopes(mut self, scopes: impl Into<Vec<String>>) -> Self {
        self.scopes = Some(Some(scopes.into()));
        self
    }

    /// Sends `scopes` as `null`, clearing it.
    #[must_use]
    pub fn clear_scopes(mut self) -> Self {
        self.scopes = Some(None);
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

impl crate::models::codec::Decode for UpdateApiKeyRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("default_lane")?;
        let field_1 = fields.nullable("max_llm_rpm")?;
        let field_2 = fields.nullable("max_llm_tpm")?;
        let field_3 = fields.nullable("month_tokens")?;
        let field_4 = fields.nullable("name")?;
        let field_5 = fields.nullable("off_peak_only")?;
        let field_6 = fields.nullable("scopes")?;
        let field_7 = fields.nullable("slot_tokens")?;
        let rest = fields.rest()?;
        Ok(Self {
            default_lane: field_0,
            max_llm_rpm: field_1,
            max_llm_tpm: field_2,
            month_tokens: field_3,
            name: field_4,
            off_peak_only: field_5,
            scopes: field_6,
            slot_tokens: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdateApiKeyRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "default_lane", &self.default_lane)?;
        crate::models::codec::put_some(out, "max_llm_rpm", &self.max_llm_rpm)?;
        crate::models::codec::put_some(out, "max_llm_tpm", &self.max_llm_tpm)?;
        crate::models::codec::put_some(out, "month_tokens", &self.month_tokens)?;
        crate::models::codec::put_some(out, "name", &self.name)?;
        crate::models::codec::put_some(out, "off_peak_only", &self.off_peak_only)?;
        crate::models::codec::put_some(out, "scopes", &self.scopes)?;
        crate::models::codec::put_some(out, "slot_tokens", &self.slot_tokens)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpdateApiKeyRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdateApiKeyRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
