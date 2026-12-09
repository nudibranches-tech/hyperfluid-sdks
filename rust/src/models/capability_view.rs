// this file is @generated

/// A capability: the folder of `specs/` that holds a product's, or a part's, functional and technical files.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CapabilityView {
    pub name: String,

    /// The part its files describe; absent for the product itself.
    pub part: Option<String>,

    pub spec_path: Option<String>,

    pub technical_path: Option<String>,

    /// The feature's title, from its document (`# <title>`); absent when the document has none.
    pub title: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CapabilityView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>) -> Self {
        Self {
            name: name.into(),
            part: None,
            spec_path: None,
            technical_path: None,
            title: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CapabilityView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("name")?;
        let field_1 = fields.optional("part")?;
        let field_2 = fields.optional("spec_path")?;
        let field_3 = fields.optional("technical_path")?;
        let field_4 = fields.optional("title")?;
        let rest = fields.rest()?;
        Ok(Self {
            name: field_0,
            part: field_1,
            spec_path: field_2,
            technical_path: field_3,
            title: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CapabilityView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "part", &self.part)?;
        crate::models::codec::put_some(out, "spec_path", &self.spec_path)?;
        crate::models::codec::put_some(out, "technical_path", &self.technical_path)?;
        crate::models::codec::put_some(out, "title", &self.title)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CapabilityView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CapabilityView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
