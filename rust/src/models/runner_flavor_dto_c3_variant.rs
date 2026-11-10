// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct RunnerFlavorDtoC3Variant {
    pub kind: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RunnerFlavorDtoC3Variant {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            kind: "c3".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RunnerFlavorDtoC3Variant {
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

impl crate::models::codec::Encode for RunnerFlavorDtoC3Variant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("kind", &self.kind)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RunnerFlavorDtoC3Variant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RunnerFlavorDtoC3Variant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}

/// Sets `kind` to `c3`.
impl Default for RunnerFlavorDtoC3Variant {
    fn default() -> Self {
        Self {
            kind: "c3".into(),
            extra: serde_json::Map::new(),
        }
    }
}
