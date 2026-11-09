// this file is @generated

/// Request to create a context provider.
#[derive(Clone, Debug, PartialEq)]
pub struct CreateContextProviderBody {
    /// Configuration JSON based on provider type
    pub config: serde_json::Value,

    pub enabled: Option<Option<bool>>,

    pub name: String,

    /// Provider type: "csv" or "http_api"
    pub provider_type: String,

    pub sync_interval_seconds: Option<Option<i32>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateContextProviderBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        config: serde_json::Value,
        name: impl Into<String>,
        provider_type: impl Into<String>,
    ) -> Self {
        Self {
            config,
            enabled: None,
            name: name.into(),
            provider_type: provider_type.into(),
            sync_interval_seconds: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `enabled`.
    #[must_use]
    pub fn enabled(mut self, enabled: impl Into<bool>) -> Self {
        self.enabled = Some(Some(enabled.into()));
        self
    }

    /// Sends `enabled` as `null`, clearing it.
    #[must_use]
    pub fn clear_enabled(mut self) -> Self {
        self.enabled = Some(None);
        self
    }

    /// Sets `sync_interval_seconds`.
    #[must_use]
    pub fn sync_interval_seconds(mut self, sync_interval_seconds: impl Into<i32>) -> Self {
        self.sync_interval_seconds = Some(Some(sync_interval_seconds.into()));
        self
    }

    /// Sends `sync_interval_seconds` as `null`, clearing it.
    #[must_use]
    pub fn clear_sync_interval_seconds(mut self) -> Self {
        self.sync_interval_seconds = Some(None);
        self
    }
}

impl crate::models::codec::Decode for CreateContextProviderBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("config")?;
        let field_1 = fields.nullable("enabled")?;
        let field_2 = fields.required("name")?;
        let field_3 = fields.required("provider_type")?;
        let field_4 = fields.nullable("sync_interval_seconds")?;
        let rest = fields.rest()?;
        Ok(Self {
            config: field_0,
            enabled: field_1,
            name: field_2,
            provider_type: field_3,
            sync_interval_seconds: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateContextProviderBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("config", &self.config)?;
        crate::models::codec::put_some(out, "enabled", &self.enabled)?;
        out.put("name", &self.name)?;
        out.put("provider_type", &self.provider_type)?;
        crate::models::codec::put_some(out, "sync_interval_seconds", &self.sync_interval_seconds)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateContextProviderBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateContextProviderBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
