// this file is @generated

/// Quantities of your own, inside the platform bounds. Kubernetes quantity
/// strings: CPU as cores (`"2"`) or millicores (`"1500m"`), memory and
/// disk with a binary suffix (`"6Gi"`). Rejected with a 400 naming the
/// bound when outside `custom_bounds`.
#[derive(Clone, Debug, PartialEq)]
pub struct RunnerFlavorDtoCustomVariant {
    /// Runner container CPU; the Docker sidecar gets half.
    pub cpu: String,

    /// Docker data root size (image layers, build cache).
    pub disk: String,

    pub kind: String,

    /// Runner container memory; the Docker sidecar gets the same, so the
    /// pod costs twice this.
    pub memory: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RunnerFlavorDtoCustomVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(cpu: impl Into<String>, disk: impl Into<String>, memory: impl Into<String>) -> Self {
        Self {
            cpu: cpu.into(),
            disk: disk.into(),
            kind: "custom".into(),
            memory: memory.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RunnerFlavorDtoCustomVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("cpu")?;
        let field_1 = fields.required("disk")?;
        let field_2 = fields.required("kind")?;
        let field_3 = fields.required("memory")?;
        let rest = fields.rest()?;
        Ok(Self {
            cpu: field_0,
            disk: field_1,
            kind: field_2,
            memory: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RunnerFlavorDtoCustomVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("cpu", &self.cpu)?;
        out.put("disk", &self.disk)?;
        out.put("kind", &self.kind)?;
        out.put("memory", &self.memory)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RunnerFlavorDtoCustomVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RunnerFlavorDtoCustomVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
