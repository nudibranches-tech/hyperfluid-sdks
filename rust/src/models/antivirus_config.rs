// this file is @generated

/// Antivirus scanning configuration. Disabled by default; ClamAV slot for future use.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct AntivirusConfig {
    /// Enable AV scanning. Requires `endpoint` to be set.
    pub enabled: Option<bool>,

    /// ClamAV clamd endpoint, e.g. `"tcp://clamav:3310"` or `"unix:///var/run/clamav/clamd.sock"`.
    pub endpoint: Option<String>,

    /// S3 prefix for quarantined attachments.
    /// Defaults to `"<destination_prefix>/quarantine/"` when not set.
    pub quarantine_prefix: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AntivirusConfig {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            enabled: None,
            endpoint: None,
            quarantine_prefix: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `enabled`.
    #[must_use]
    pub fn enabled(mut self, enabled: impl Into<bool>) -> Self {
        self.enabled = Some(enabled.into());
        self
    }

    /// Sets `endpoint`.
    #[must_use]
    pub fn endpoint(mut self, endpoint: impl Into<String>) -> Self {
        self.endpoint = Some(endpoint.into());
        self
    }

    /// Sets `quarantine_prefix`.
    #[must_use]
    pub fn quarantine_prefix(mut self, quarantine_prefix: impl Into<String>) -> Self {
        self.quarantine_prefix = Some(quarantine_prefix.into());
        self
    }
}

impl crate::models::codec::Decode for AntivirusConfig {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("enabled")?;
        let field_1 = fields.optional("endpoint")?;
        let field_2 = fields.optional("quarantine_prefix")?;
        let rest = fields.rest()?;
        Ok(Self {
            enabled: field_0,
            endpoint: field_1,
            quarantine_prefix: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AntivirusConfig {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "enabled", &self.enabled)?;
        crate::models::codec::put_some(out, "endpoint", &self.endpoint)?;
        crate::models::codec::put_some(out, "quarantine_prefix", &self.quarantine_prefix)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AntivirusConfig {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AntivirusConfig {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
