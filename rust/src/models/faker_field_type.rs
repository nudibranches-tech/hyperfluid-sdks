// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct FakerFieldType {
    pub category: String,

    pub description: String,

    pub field_type: String,

    pub generator: Option<String>,

    pub name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FakerFieldType {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        category: impl Into<String>,
        description: impl Into<String>,
        field_type: impl Into<String>,
        name: impl Into<String>,
    ) -> Self {
        Self {
            category: category.into(),
            description: description.into(),
            field_type: field_type.into(),
            generator: None,
            name: name.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for FakerFieldType {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("category")?;
        let field_1 = fields.required("description")?;
        let field_2 = fields.required("field_type")?;
        let field_3 = fields.optional("generator")?;
        let field_4 = fields.required("name")?;
        let rest = fields.rest()?;
        Ok(Self {
            category: field_0,
            description: field_1,
            field_type: field_2,
            generator: field_3,
            name: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for FakerFieldType {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("category", &self.category)?;
        out.put("description", &self.description)?;
        out.put("field_type", &self.field_type)?;
        crate::models::codec::put_some(out, "generator", &self.generator)?;
        out.put("name", &self.name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for FakerFieldType {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for FakerFieldType {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
