// this file is @generated

/// A typed attribute of an Object Type, optionally mapped to a physical
/// column of the backing table. `data_type` is a free-form semantic type
/// (string/integer/double/boolean/date/timestamp/geo/array/struct/...),
/// intentionally not a Rust enum — same posture as the migration's own
/// comment: the vocabulary must evolve without a schema migration.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PropertyDefinition {
    pub api_name: String,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub data_type: String,

    pub description: Option<String>,

    pub display_name: String,

    pub id: uuid::Uuid,

    pub is_primary_key: bool,

    pub is_title: bool,

    pub object_type_id: uuid::Uuid,

    pub source_column: Option<String>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PropertyDefinition {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        api_name: impl Into<String>,
        created_at: chrono::DateTime<chrono::Utc>,
        data_type: impl Into<String>,
        display_name: impl Into<String>,
        id: uuid::Uuid,
        is_primary_key: bool,
        is_title: bool,
        object_type_id: uuid::Uuid,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            api_name: api_name.into(),
            created_at,
            data_type: data_type.into(),
            description: None,
            display_name: display_name.into(),
            id,
            is_primary_key,
            is_title,
            object_type_id,
            source_column: None,
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PropertyDefinition {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("api_name")?;
        let field_1 = fields.required("created_at")?;
        let field_2 = fields.required("data_type")?;
        let field_3 = fields.optional("description")?;
        let field_4 = fields.required("display_name")?;
        let field_5 = fields.required("id")?;
        let field_6 = fields.required("is_primary_key")?;
        let field_7 = fields.required("is_title")?;
        let field_8 = fields.required("object_type_id")?;
        let field_9 = fields.optional("source_column")?;
        let field_10 = fields.required("updated_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            api_name: field_0,
            created_at: field_1,
            data_type: field_2,
            description: field_3,
            display_name: field_4,
            id: field_5,
            is_primary_key: field_6,
            is_title: field_7,
            object_type_id: field_8,
            source_column: field_9,
            updated_at: field_10,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PropertyDefinition {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("api_name", &self.api_name)?;
        out.put("created_at", &self.created_at)?;
        out.put("data_type", &self.data_type)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        out.put("display_name", &self.display_name)?;
        out.put("id", &self.id)?;
        out.put("is_primary_key", &self.is_primary_key)?;
        out.put("is_title", &self.is_title)?;
        out.put("object_type_id", &self.object_type_id)?;
        crate::models::codec::put_some(out, "source_column", &self.source_column)?;
        out.put("updated_at", &self.updated_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PropertyDefinition {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PropertyDefinition {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
