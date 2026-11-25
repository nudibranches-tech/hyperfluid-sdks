// this file is @generated

/// One image to keep warm in a proxy's cache.
#[derive(Clone, Debug, PartialEq)]
pub struct MirrorImageBody {
    /// Tag or digest to pre-sync (`16`, `sha256:...`).
    pub reference: String,

    /// Repository path on the upstream (`library/postgres`).
    pub repository: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl MirrorImageBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(reference: impl Into<String>, repository: impl Into<String>) -> Self {
        Self {
            reference: reference.into(),
            repository: repository.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for MirrorImageBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("reference")?;
        let field_1 = fields.required("repository")?;
        let rest = fields.rest()?;
        Ok(Self {
            reference: field_0,
            repository: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for MirrorImageBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("reference", &self.reference)?;
        out.put("repository", &self.repository)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for MirrorImageBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for MirrorImageBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
