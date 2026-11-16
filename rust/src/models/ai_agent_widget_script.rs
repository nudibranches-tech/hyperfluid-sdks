// this file is @generated

/// The script this console serves, for the snippet. Paths are relative to the
/// console's own origin.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AiAgentWidgetScript {
    /// The content id in `pinned_path` (16 hex characters of the bundle's sha256).
    pub build: String,

    /// `/widget/v1/agent.js`: follows fixes.
    pub floating_path: String,

    /// `sha384-…`, the `integrity` attribute of the pinned tag.
    pub integrity: String,

    /// `/widget/v<version>/<build>/agent.js`: immutable, for the SRI form. Content
    /// addressed: a new build is a new path, and this console serves only its own
    /// build, so a pinned tag must be copied again after a console upgrade. The
    /// floating path is the default to offer.
    pub pinned_path: String,

    pub version: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AiAgentWidgetScript {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        build: impl Into<String>,
        floating_path: impl Into<String>,
        integrity: impl Into<String>,
        pinned_path: impl Into<String>,
        version: impl Into<String>,
    ) -> Self {
        Self {
            build: build.into(),
            floating_path: floating_path.into(),
            integrity: integrity.into(),
            pinned_path: pinned_path.into(),
            version: version.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AiAgentWidgetScript {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("build")?;
        let field_1 = fields.required("floating_path")?;
        let field_2 = fields.required("integrity")?;
        let field_3 = fields.required("pinned_path")?;
        let field_4 = fields.required("version")?;
        let rest = fields.rest()?;
        Ok(Self {
            build: field_0,
            floating_path: field_1,
            integrity: field_2,
            pinned_path: field_3,
            version: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AiAgentWidgetScript {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("build", &self.build)?;
        out.put("floating_path", &self.floating_path)?;
        out.put("integrity", &self.integrity)?;
        out.put("pinned_path", &self.pinned_path)?;
        out.put("version", &self.version)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AiAgentWidgetScript {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AiAgentWidgetScript {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
