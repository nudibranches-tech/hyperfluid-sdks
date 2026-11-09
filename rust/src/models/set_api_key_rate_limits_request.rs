// this file is @generated

/// Replace this key's tenant-set rate ceilings. Sent whole, never merged: an
/// absent (or null) axis CLEARS that ceiling, because clearing one is exactly
/// the operation an admin performs to loosen a limit and a merge patch would
/// read it as "leave it alone" (the same rule ADR-0039 applies to policies).
#[derive(Clone, Debug, Default, PartialEq)]
pub struct SetApiKeyRateLimitsRequest {
    pub max_llm_rpm: Option<Option<i32>>,

    pub max_llm_tpm: Option<Option<i64>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SetApiKeyRateLimitsRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            max_llm_rpm: None,
            max_llm_tpm: None,
            extra: serde_json::Map::new(),
        }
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
}

impl crate::models::codec::Decode for SetApiKeyRateLimitsRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("max_llm_rpm")?;
        let field_1 = fields.nullable("max_llm_tpm")?;
        let rest = fields.rest()?;
        Ok(Self {
            max_llm_rpm: field_0,
            max_llm_tpm: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SetApiKeyRateLimitsRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "max_llm_rpm", &self.max_llm_rpm)?;
        crate::models::codec::put_some(out, "max_llm_tpm", &self.max_llm_tpm)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SetApiKeyRateLimitsRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SetApiKeyRateLimitsRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
