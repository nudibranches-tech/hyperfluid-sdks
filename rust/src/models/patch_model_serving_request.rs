// this file is @generated

#[derive(Clone, Debug, Default, PartialEq)]
pub struct PatchModelServingRequest {
    /// Start (`true`) or stop (`false`) the workload (#3712).
    ///
    /// Stopping releases the GPUs and keeps the resource listed, inspectable
    /// and deletable. Starting re-runs the FULL admission preflight — a
    /// workload the platform stopped for going over budget cannot be started
    /// back into that state by flipping a flag.
    pub enabled: Option<Option<bool>>,

    /// Target replica count for scaling
    pub replicas: Option<Option<i32>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PatchModelServingRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            enabled: None,
            replicas: None,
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

    /// Sets `replicas`.
    #[must_use]
    pub fn replicas(mut self, replicas: impl Into<i32>) -> Self {
        self.replicas = Some(Some(replicas.into()));
        self
    }

    /// Sends `replicas` as `null`, clearing it.
    #[must_use]
    pub fn clear_replicas(mut self) -> Self {
        self.replicas = Some(None);
        self
    }
}

impl crate::models::codec::Decode for PatchModelServingRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("enabled")?;
        let field_1 = fields.nullable("replicas")?;
        let rest = fields.rest()?;
        Ok(Self {
            enabled: field_0,
            replicas: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PatchModelServingRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "enabled", &self.enabled)?;
        crate::models::codec::put_some(out, "replicas", &self.replicas)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PatchModelServingRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PatchModelServingRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
