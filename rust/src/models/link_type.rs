// this file is @generated

/// A typed, directed relationship between two Object Types — the analogue of
/// a JOIN between their backing tables. Relationships are modelled
/// explicitly, never inferred.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct LinkType {
    pub api_name: String,

    /// `one_to_one`, `one_to_many` or `many_to_many`.
    pub cardinality: String,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub description: Option<String>,

    pub display_name: String,

    pub id: uuid::Uuid,

    pub organization_id: uuid::Uuid,

    pub source_object_type_id: uuid::Uuid,

    pub source_property: Option<String>,

    pub target_object_type_id: uuid::Uuid,

    pub target_property: Option<String>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl LinkType {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        api_name: impl Into<String>,
        cardinality: impl Into<String>,
        created_at: chrono::DateTime<chrono::Utc>,
        display_name: impl Into<String>,
        id: uuid::Uuid,
        organization_id: uuid::Uuid,
        source_object_type_id: uuid::Uuid,
        target_object_type_id: uuid::Uuid,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            api_name: api_name.into(),
            cardinality: cardinality.into(),
            created_at,
            description: None,
            display_name: display_name.into(),
            id,
            organization_id,
            source_object_type_id,
            source_property: None,
            target_object_type_id,
            target_property: None,
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for LinkType {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("api_name")?;
        let field_1 = fields.required("cardinality")?;
        let field_2 = fields.required("created_at")?;
        let field_3 = fields.optional("description")?;
        let field_4 = fields.required("display_name")?;
        let field_5 = fields.required("id")?;
        let field_6 = fields.required("organization_id")?;
        let field_7 = fields.required("source_object_type_id")?;
        let field_8 = fields.optional("source_property")?;
        let field_9 = fields.required("target_object_type_id")?;
        let field_10 = fields.optional("target_property")?;
        let field_11 = fields.required("updated_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            api_name: field_0,
            cardinality: field_1,
            created_at: field_2,
            description: field_3,
            display_name: field_4,
            id: field_5,
            organization_id: field_6,
            source_object_type_id: field_7,
            source_property: field_8,
            target_object_type_id: field_9,
            target_property: field_10,
            updated_at: field_11,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for LinkType {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("api_name", &self.api_name)?;
        out.put("cardinality", &self.cardinality)?;
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        out.put("display_name", &self.display_name)?;
        out.put("id", &self.id)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("source_object_type_id", &self.source_object_type_id)?;
        crate::models::codec::put_some(out, "source_property", &self.source_property)?;
        out.put("target_object_type_id", &self.target_object_type_id)?;
        crate::models::codec::put_some(out, "target_property", &self.target_property)?;
        out.put("updated_at", &self.updated_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for LinkType {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for LinkType {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
