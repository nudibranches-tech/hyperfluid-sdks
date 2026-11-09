// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct CreateLinkTypeRequest {
    pub api_name: String,

    pub cardinality: String,

    pub description: Option<Option<String>>,

    pub display_name: String,

    pub source_object_type_id: uuid::Uuid,

    pub source_property: Option<Option<String>>,

    pub target_object_type_id: uuid::Uuid,

    pub target_property: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateLinkTypeRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        api_name: impl Into<String>,
        cardinality: impl Into<String>,
        display_name: impl Into<String>,
        source_object_type_id: uuid::Uuid,
        target_object_type_id: uuid::Uuid,
    ) -> Self {
        Self {
            api_name: api_name.into(),
            cardinality: cardinality.into(),
            description: None,
            display_name: display_name.into(),
            source_object_type_id,
            source_property: None,
            target_object_type_id,
            target_property: None,
            extra: serde_json::Map::new(),
        }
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

    /// Sets `source_property`.
    #[must_use]
    pub fn source_property(mut self, source_property: impl Into<String>) -> Self {
        self.source_property = Some(Some(source_property.into()));
        self
    }

    /// Sends `source_property` as `null`, clearing it.
    #[must_use]
    pub fn clear_source_property(mut self) -> Self {
        self.source_property = Some(None);
        self
    }

    /// Sets `target_property`.
    #[must_use]
    pub fn target_property(mut self, target_property: impl Into<String>) -> Self {
        self.target_property = Some(Some(target_property.into()));
        self
    }

    /// Sends `target_property` as `null`, clearing it.
    #[must_use]
    pub fn clear_target_property(mut self) -> Self {
        self.target_property = Some(None);
        self
    }
}

impl crate::models::codec::Decode for CreateLinkTypeRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("api_name")?;
        let field_1 = fields.required("cardinality")?;
        let field_2 = fields.nullable("description")?;
        let field_3 = fields.required("display_name")?;
        let field_4 = fields.required("source_object_type_id")?;
        let field_5 = fields.nullable("source_property")?;
        let field_6 = fields.required("target_object_type_id")?;
        let field_7 = fields.nullable("target_property")?;
        let rest = fields.rest()?;
        Ok(Self {
            api_name: field_0,
            cardinality: field_1,
            description: field_2,
            display_name: field_3,
            source_object_type_id: field_4,
            source_property: field_5,
            target_object_type_id: field_6,
            target_property: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateLinkTypeRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("api_name", &self.api_name)?;
        out.put("cardinality", &self.cardinality)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        out.put("display_name", &self.display_name)?;
        out.put("source_object_type_id", &self.source_object_type_id)?;
        crate::models::codec::put_some(out, "source_property", &self.source_property)?;
        out.put("target_object_type_id", &self.target_object_type_id)?;
        crate::models::codec::put_some(out, "target_property", &self.target_property)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateLinkTypeRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateLinkTypeRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
