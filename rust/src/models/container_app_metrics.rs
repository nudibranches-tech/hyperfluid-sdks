// this file is @generated

/// Where a `ContainerApp` serves its Prometheus metrics.
#[derive(Clone, Debug, PartialEq)]
pub struct ContainerAppMetrics {
    /// HTTP path of the metrics endpoint. Absent means `/metrics`; the default
    /// is resolved by the operator at reconcile time and never written into the
    /// spec, so it can change without leaving existing apps frozen on the old
    /// value. Must start with `/` and contain no whitespace.
    pub path: Option<String>,

    /// Name of the `network.ports` entry serving the metrics endpoint
    /// (e.g. `metrics`). Must be a declared port; the operator resolves it to
    /// the container port number.
    pub port: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ContainerAppMetrics {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(port: impl Into<String>) -> Self {
        Self {
            path: None,
            port: port.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `path`.
    #[must_use]
    pub fn path(mut self, path: impl Into<String>) -> Self {
        self.path = Some(path.into());
        self
    }
}

impl crate::models::codec::Decode for ContainerAppMetrics {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("path")?;
        let field_1 = fields.required("port")?;
        let rest = fields.rest()?;
        Ok(Self {
            path: field_0,
            port: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ContainerAppMetrics {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "path", &self.path)?;
        out.put("port", &self.port)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ContainerAppMetrics {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ContainerAppMetrics {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
