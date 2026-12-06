// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct CreateApiKeyRequest {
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

    pub name: String,

    pub scopes: Option<Vec<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateApiKeyRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>) -> Self {
        Self {
            expires_in_days: None,
            harbor_id: None,
            max_llm_rpm: None,
            max_llm_tpm: None,
            name: name.into(),
            scopes: None,
            extra: serde_json::Map::new(),
        }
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

    /// Sets `scopes`.
    #[must_use]
    pub fn scopes(mut self, scopes: impl Into<Vec<String>>) -> Self {
        self.scopes = Some(scopes.into());
        self
    }
}

impl crate::models::codec::Decode for CreateApiKeyRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("expires_in_days")?;
        let field_1 = fields.nullable("harbor_id")?;
        let field_2 = fields.nullable("max_llm_rpm")?;
        let field_3 = fields.nullable("max_llm_tpm")?;
        let field_4 = fields.required("name")?;
        let field_5 = fields.optional("scopes")?;
        let rest = fields.rest()?;
        Ok(Self {
            expires_in_days: field_0,
            harbor_id: field_1,
            max_llm_rpm: field_2,
            max_llm_tpm: field_3,
            name: field_4,
            scopes: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateApiKeyRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "expires_in_days", &self.expires_in_days)?;
        crate::models::codec::put_some(out, "harbor_id", &self.harbor_id)?;
        crate::models::codec::put_some(out, "max_llm_rpm", &self.max_llm_rpm)?;
        crate::models::codec::put_some(out, "max_llm_tpm", &self.max_llm_tpm)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "scopes", &self.scopes)?;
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
