// this file is @generated
use super::volume_default_level::VolumeDefaultLevel;

/// The backend a volume of the product lands on when the request names none.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct VolumeBackendDefault {
    pub backend: String,

    pub level: VolumeDefaultLevel,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl VolumeBackendDefault {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(backend: impl Into<String>, level: impl Into<VolumeDefaultLevel>) -> Self {
        Self {
            backend: backend.into(),
            level: level.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for VolumeBackendDefault {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("backend")?;
        let field_1 = fields.required("level")?;
        let rest = fields.rest()?;
        Ok(Self {
            backend: field_0,
            level: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for VolumeBackendDefault {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("backend", &self.backend)?;
        out.put("level", &self.level)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for VolumeBackendDefault {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for VolumeBackendDefault {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
