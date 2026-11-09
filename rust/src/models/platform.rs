// this file is @generated

/// An OS/architecture pair. Shared with the registry read views
/// ([`TagResponse`](crate::hf_console::inbound::http::handlers::registry_views::TagResponse)`::platforms`)
/// — a single `Platform` DTO rather than a second one per consumer.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct Platform {
    pub arch: String,

    pub os: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl Platform {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(arch: impl Into<String>, os: impl Into<String>) -> Self {
        Self {
            arch: arch.into(),
            os: os.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for Platform {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("arch")?;
        let field_1 = fields.required("os")?;
        let rest = fields.rest()?;
        Ok(Self {
            arch: field_0,
            os: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for Platform {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("arch", &self.arch)?;
        out.put("os", &self.os)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for Platform {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for Platform {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
