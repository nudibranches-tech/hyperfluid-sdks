// this file is @generated

/// Idle auto-suspend policy.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct AutoSuspendInput {
    pub enabled: Option<bool>,

    pub idle_minutes: Option<i32>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AutoSuspendInput {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            enabled: None,
            idle_minutes: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `enabled`.
    #[must_use]
    pub fn enabled(mut self, enabled: impl Into<bool>) -> Self {
        self.enabled = Some(enabled.into());
        self
    }

    /// Sets `idle_minutes`.
    #[must_use]
    pub fn idle_minutes(mut self, idle_minutes: impl Into<i32>) -> Self {
        self.idle_minutes = Some(idle_minutes.into());
        self
    }
}

impl crate::models::codec::Decode for AutoSuspendInput {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("enabled")?;
        let field_1 = fields.optional("idle_minutes")?;
        let rest = fields.rest()?;
        Ok(Self {
            enabled: field_0,
            idle_minutes: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AutoSuspendInput {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "enabled", &self.enabled)?;
        crate::models::codec::put_some(out, "idle_minutes", &self.idle_minutes)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AutoSuspendInput {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AutoSuspendInput {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
