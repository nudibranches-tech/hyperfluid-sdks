// this file is @generated

/// Written before the origin was recorded.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AccessOriginUnknownVariant {
    pub kind: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AccessOriginUnknownVariant {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            kind: "unknown".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AccessOriginUnknownVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("kind")?;
        let rest = fields.rest()?;
        Ok(Self {
            kind: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AccessOriginUnknownVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("kind", &self.kind)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AccessOriginUnknownVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AccessOriginUnknownVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}

/// Sets `kind` to `unknown`.
impl Default for AccessOriginUnknownVariant {
    fn default() -> Self {
        Self {
            kind: "unknown".into(),
            extra: serde_json::Map::new(),
        }
    }
}
