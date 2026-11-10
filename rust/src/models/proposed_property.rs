// this file is @generated

/// One proposed [`PropertyDefinition`] on a [`ProposedObjectType`].
#[derive(Clone, Debug, PartialEq)]
pub struct ProposedProperty {
    pub api_name: String,

    /// One of string|integer|double|boolean|date|timestamp (open-ended like
    /// [`PropertyDefinition::data_type`] — not validated against a closed
    /// set, since the vocabulary is free-form by design).
    pub data_type: String,

    pub description: Option<String>,

    pub display_name: String,

    pub is_primary_key: Option<bool>,

    pub is_title: Option<bool>,

    pub source_column: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ProposedProperty {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        api_name: impl Into<String>,
        data_type: impl Into<String>,
        display_name: impl Into<String>,
        source_column: impl Into<String>,
    ) -> Self {
        Self {
            api_name: api_name.into(),
            data_type: data_type.into(),
            description: None,
            display_name: display_name.into(),
            is_primary_key: None,
            is_title: None,
            source_column: source_column.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `description`.
    #[must_use]
    pub fn description(mut self, description: impl Into<String>) -> Self {
        self.description = Some(description.into());
        self
    }

    /// Sets `is_primary_key`.
    #[must_use]
    pub fn is_primary_key(mut self, is_primary_key: impl Into<bool>) -> Self {
        self.is_primary_key = Some(is_primary_key.into());
        self
    }

    /// Sets `is_title`.
    #[must_use]
    pub fn is_title(mut self, is_title: impl Into<bool>) -> Self {
        self.is_title = Some(is_title.into());
        self
    }
}

impl crate::models::codec::Decode for ProposedProperty {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("api_name")?;
        let field_1 = fields.required("data_type")?;
        let field_2 = fields.optional("description")?;
        let field_3 = fields.required("display_name")?;
        let field_4 = fields.optional("is_primary_key")?;
        let field_5 = fields.optional("is_title")?;
        let field_6 = fields.required("source_column")?;
        let rest = fields.rest()?;
        Ok(Self {
            api_name: field_0,
            data_type: field_1,
            description: field_2,
            display_name: field_3,
            is_primary_key: field_4,
            is_title: field_5,
            source_column: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ProposedProperty {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("api_name", &self.api_name)?;
        out.put("data_type", &self.data_type)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        out.put("display_name", &self.display_name)?;
        crate::models::codec::put_some(out, "is_primary_key", &self.is_primary_key)?;
        crate::models::codec::put_some(out, "is_title", &self.is_title)?;
        out.put("source_column", &self.source_column)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ProposedProperty {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ProposedProperty {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
