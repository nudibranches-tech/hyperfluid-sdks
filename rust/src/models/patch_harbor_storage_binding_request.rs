// this file is @generated

#[derive(Clone, Debug, Default, PartialEq)]
pub struct PatchHarborStorageBindingRequest {
    /// New per-tenant storage quota in GB. Enforced by RGW on the tenant
    /// owner. Omit to leave the quota unchanged.
    pub quota_gb: Option<Option<i32>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PatchHarborStorageBindingRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            quota_gb: None,
            extra: serde_json::Map::new(),
        }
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
}

impl crate::models::codec::Decode for PatchHarborStorageBindingRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("quota_gb")?;
        let rest = fields.rest()?;
        Ok(Self {
            quota_gb: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PatchHarborStorageBindingRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "quota_gb", &self.quota_gb)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PatchHarborStorageBindingRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PatchHarborStorageBindingRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
