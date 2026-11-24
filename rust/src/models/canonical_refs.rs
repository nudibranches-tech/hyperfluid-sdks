// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CanonicalRefs {
    pub attack_class: String,

    pub boundary: String,

    pub lifecycle: Option<String>,

    pub subsystem: String,

    pub surface: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CanonicalRefs {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        attack_class: impl Into<String>,
        boundary: impl Into<String>,
        subsystem: impl Into<String>,
        surface: impl Into<String>,
    ) -> Self {
        Self {
            attack_class: attack_class.into(),
            boundary: boundary.into(),
            lifecycle: None,
            subsystem: subsystem.into(),
            surface: surface.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CanonicalRefs {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("attack_class")?;
        let field_1 = fields.required("boundary")?;
        let field_2 = fields.optional("lifecycle")?;
        let field_3 = fields.required("subsystem")?;
        let field_4 = fields.required("surface")?;
        let rest = fields.rest()?;
        Ok(Self {
            attack_class: field_0,
            boundary: field_1,
            lifecycle: field_2,
            subsystem: field_3,
            surface: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CanonicalRefs {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("attack_class", &self.attack_class)?;
        out.put("boundary", &self.boundary)?;
        crate::models::codec::put_some(out, "lifecycle", &self.lifecycle)?;
        out.put("subsystem", &self.subsystem)?;
        out.put("surface", &self.surface)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CanonicalRefs {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CanonicalRefs {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
