// this file is @generated

/// The template `yggdrasil.yaml` names, and the newer one offered.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct TemplateFact {
    pub available: Option<String>,

    pub id: String,

    pub name: String,

    /// The template signs people in: a state seen as a Role can be rendered.
    pub sign_in: bool,

    pub version: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TemplateFact {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        id: impl Into<String>,
        name: impl Into<String>,
        sign_in: bool,
        version: impl Into<String>,
    ) -> Self {
        Self {
            available: None,
            id: id.into(),
            name: name.into(),
            sign_in,
            version: version.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for TemplateFact {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("available")?;
        let field_1 = fields.required("id")?;
        let field_2 = fields.required("name")?;
        let field_3 = fields.required("sign_in")?;
        let field_4 = fields.required("version")?;
        let rest = fields.rest()?;
        Ok(Self {
            available: field_0,
            id: field_1,
            name: field_2,
            sign_in: field_3,
            version: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for TemplateFact {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "available", &self.available)?;
        out.put("id", &self.id)?;
        out.put("name", &self.name)?;
        out.put("sign_in", &self.sign_in)?;
        out.put("version", &self.version)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for TemplateFact {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for TemplateFact {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
