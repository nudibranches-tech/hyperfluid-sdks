// this file is @generated

/// Column definition for table creation
#[derive(Clone, Debug, PartialEq)]
pub struct IcebergColumnDefinition {
    pub comment: Option<String>,

    pub data_type: String,

    pub name: String,

    pub nullable: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl IcebergColumnDefinition {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data_type: impl Into<String>, name: impl Into<String>, nullable: bool) -> Self {
        Self {
            comment: None,
            data_type: data_type.into(),
            name: name.into(),
            nullable,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `comment`.
    #[must_use]
    pub fn comment(mut self, comment: impl Into<String>) -> Self {
        self.comment = Some(comment.into());
        self
    }
}

impl crate::models::codec::Decode for IcebergColumnDefinition {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("comment")?;
        let field_1 = fields.required("data_type")?;
        let field_2 = fields.required("name")?;
        let field_3 = fields.required("nullable")?;
        let rest = fields.rest()?;
        Ok(Self {
            comment: field_0,
            data_type: field_1,
            name: field_2,
            nullable: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for IcebergColumnDefinition {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "comment", &self.comment)?;
        out.put("data_type", &self.data_type)?;
        out.put("name", &self.name)?;
        out.put("nullable", &self.nullable)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for IcebergColumnDefinition {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for IcebergColumnDefinition {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
