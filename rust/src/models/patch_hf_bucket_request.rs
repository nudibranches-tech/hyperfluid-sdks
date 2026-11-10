// this file is @generated

#[derive(Clone, Debug, Default, PartialEq)]
pub struct PatchHfBucketRequest {
    /// Toggle write freeze. Reads stay unaffected.
    pub freeze_writes: Option<Option<bool>>,

    /// New per-bucket quota in GB. `Some(0)` clears the quota (admins only).
    pub quota_gb: Option<Option<i32>>,

    /// Raise or lower the data classification (ADR-0048 D3, decision 13).
    /// Raising to `High` is refused when the bucket's zone resolves to a
    /// backend whose perimeter is `Outside` the customer's certified
    /// perimeter.
    pub sensitivity: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PatchHfBucketRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            freeze_writes: None,
            quota_gb: None,
            sensitivity: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `freeze_writes`.
    #[must_use]
    pub fn freeze_writes(mut self, freeze_writes: impl Into<bool>) -> Self {
        self.freeze_writes = Some(Some(freeze_writes.into()));
        self
    }

    /// Sends `freeze_writes` as `null`, clearing it.
    #[must_use]
    pub fn clear_freeze_writes(mut self) -> Self {
        self.freeze_writes = Some(None);
        self
    }

    /// Sets `quota_gb`.
    #[must_use]
    pub fn quota_gb(mut self, quota_gb: impl Into<i32>) -> Self {
        self.quota_gb = Some(Some(quota_gb.into()));
        self
    }

    /// Sends `quota_gb` as `null`, clearing it.
    #[must_use]
    pub fn clear_quota_gb(mut self) -> Self {
        self.quota_gb = Some(None);
        self
    }

    /// Sets `sensitivity`.
    #[must_use]
    pub fn sensitivity(mut self, sensitivity: impl Into<String>) -> Self {
        self.sensitivity = Some(Some(sensitivity.into()));
        self
    }

    /// Sends `sensitivity` as `null`, clearing it.
    #[must_use]
    pub fn clear_sensitivity(mut self) -> Self {
        self.sensitivity = Some(None);
        self
    }
}

impl crate::models::codec::Decode for PatchHfBucketRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("freeze_writes")?;
        let field_1 = fields.nullable("quota_gb")?;
        let field_2 = fields.nullable("sensitivity")?;
        let rest = fields.rest()?;
        Ok(Self {
            freeze_writes: field_0,
            quota_gb: field_1,
            sensitivity: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PatchHfBucketRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "freeze_writes", &self.freeze_writes)?;
        crate::models::codec::put_some(out, "quota_gb", &self.quota_gb)?;
        crate::models::codec::put_some(out, "sensitivity", &self.sensitivity)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PatchHfBucketRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PatchHfBucketRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
