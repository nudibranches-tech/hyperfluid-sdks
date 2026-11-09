// this file is @generated

/// PATCH semantics are COALESCE-based: an absent/`null` field is left
/// unchanged, and a nullable field (`description`, `source_column`) cannot be
/// cleared back to `NULL` via PATCH — remapping a property away from a
/// physical column is delete+recreate for now.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct UpdatePropertyDefinitionRequest {
    pub data_type: Option<Option<String>>,

    pub description: Option<Option<String>>,

    pub display_name: Option<Option<String>>,

    pub is_primary_key: Option<Option<bool>>,

    pub is_title: Option<Option<bool>>,

    pub source_column: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdatePropertyDefinitionRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            data_type: None,
            description: None,
            display_name: None,
            is_primary_key: None,
            is_title: None,
            source_column: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `data_type`.
    #[must_use]
    pub fn data_type(mut self, data_type: impl Into<String>) -> Self {
        self.data_type = Some(Some(data_type.into()));
        self
    }

    /// Sends `data_type` as `null`, clearing it.
    #[must_use]
    pub fn clear_data_type(mut self) -> Self {
        self.data_type = Some(None);
        self
    }

    /// Sets `description`.
    #[must_use]
    pub fn description(mut self, description: impl Into<String>) -> Self {
        self.description = Some(Some(description.into()));
        self
    }

    /// Sends `description` as `null`, clearing it.
    #[must_use]
    pub fn clear_description(mut self) -> Self {
        self.description = Some(None);
        self
    }

    /// Sets `display_name`.
    #[must_use]
    pub fn display_name(mut self, display_name: impl Into<String>) -> Self {
        self.display_name = Some(Some(display_name.into()));
        self
    }

    /// Sends `display_name` as `null`, clearing it.
    #[must_use]
    pub fn clear_display_name(mut self) -> Self {
        self.display_name = Some(None);
        self
    }

    /// Sets `is_primary_key`.
    #[must_use]
    pub fn is_primary_key(mut self, is_primary_key: impl Into<bool>) -> Self {
        self.is_primary_key = Some(Some(is_primary_key.into()));
        self
    }

    /// Sends `is_primary_key` as `null`, clearing it.
    #[must_use]
    pub fn clear_is_primary_key(mut self) -> Self {
        self.is_primary_key = Some(None);
        self
    }

    /// Sets `is_title`.
    #[must_use]
    pub fn is_title(mut self, is_title: impl Into<bool>) -> Self {
        self.is_title = Some(Some(is_title.into()));
        self
    }

    /// Sends `is_title` as `null`, clearing it.
    #[must_use]
    pub fn clear_is_title(mut self) -> Self {
        self.is_title = Some(None);
        self
    }

    /// Sets `source_column`.
    #[must_use]
    pub fn source_column(mut self, source_column: impl Into<String>) -> Self {
        self.source_column = Some(Some(source_column.into()));
        self
    }

    /// Sends `source_column` as `null`, clearing it.
    #[must_use]
    pub fn clear_source_column(mut self) -> Self {
        self.source_column = Some(None);
        self
    }
}

impl crate::models::codec::Decode for UpdatePropertyDefinitionRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("data_type")?;
        let field_1 = fields.nullable("description")?;
        let field_2 = fields.nullable("display_name")?;
        let field_3 = fields.nullable("is_primary_key")?;
        let field_4 = fields.nullable("is_title")?;
        let field_5 = fields.nullable("source_column")?;
        let rest = fields.rest()?;
        Ok(Self {
            data_type: field_0,
            description: field_1,
            display_name: field_2,
            is_primary_key: field_3,
            is_title: field_4,
            source_column: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdatePropertyDefinitionRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "data_type", &self.data_type)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        crate::models::codec::put_some(out, "display_name", &self.display_name)?;
        crate::models::codec::put_some(out, "is_primary_key", &self.is_primary_key)?;
        crate::models::codec::put_some(out, "is_title", &self.is_title)?;
        crate::models::codec::put_some(out, "source_column", &self.source_column)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpdatePropertyDefinitionRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdatePropertyDefinitionRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
