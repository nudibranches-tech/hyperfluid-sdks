// this file is @generated

/// The design system `yggdrasil.yaml` names, and the newer version the platform offers.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DesignSystemFact {
    pub available: Option<String>,

    pub id: String,

    pub name: String,

    pub version: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DesignSystemFact {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(id: impl Into<String>, name: impl Into<String>, version: impl Into<String>) -> Self {
        Self {
            available: None,
            id: id.into(),
            name: name.into(),
            version: version.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DesignSystemFact {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("available")?;
        let field_1 = fields.required("id")?;
        let field_2 = fields.required("name")?;
        let field_3 = fields.required("version")?;
        let rest = fields.rest()?;
        Ok(Self {
            available: field_0,
            id: field_1,
            name: field_2,
            version: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DesignSystemFact {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "available", &self.available)?;
        out.put("id", &self.id)?;
        out.put("name", &self.name)?;
        out.put("version", &self.version)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DesignSystemFact {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DesignSystemFact {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
