// this file is @generated

/// Request to update a context provider.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct UpdateContextProviderBody {
    pub config: Option<serde_json::Value>,

    pub enabled: Option<Option<bool>>,

    pub name: Option<Option<String>>,

    pub sync_interval_seconds: Option<Option<i32>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateContextProviderBody {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            config: None,
            enabled: None,
            name: None,
            sync_interval_seconds: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `config`.
    #[must_use]
    pub fn config(mut self, config: impl Into<serde_json::Value>) -> Self {
        self.config = Some(config.into());
        self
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

impl crate::models::codec::Decode for UpdateContextProviderBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("config")?;
        let field_1 = fields.nullable("enabled")?;
        let field_2 = fields.nullable("name")?;
        let field_3 = fields.nullable("sync_interval_seconds")?;
        let rest = fields.rest()?;
        Ok(Self {
            config: field_0,
            enabled: field_1,
            name: field_2,
            sync_interval_seconds: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdateContextProviderBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "config", &self.config)?;
        crate::models::codec::put_some(out, "enabled", &self.enabled)?;
        crate::models::codec::put_some(out, "name", &self.name)?;
        crate::models::codec::put_some(out, "sync_interval_seconds", &self.sync_interval_seconds)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpdateContextProviderBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdateContextProviderBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
