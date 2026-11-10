// this file is @generated

/// Iceberg table metadata stored in Hyperfluid
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct IcebergTableMetadata {
    pub created_at: chrono::DateTime<chrono::Utc>,

    pub creator_id: uuid::Uuid,

    pub ddl_statement: String,

    pub id: uuid::Uuid,

    pub schema_id: uuid::Uuid,

    pub table_name: String,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl IcebergTableMetadata {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        creator_id: uuid::Uuid,
        ddl_statement: impl Into<String>,
        id: uuid::Uuid,
        schema_id: uuid::Uuid,
        table_name: impl Into<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            created_at,
            creator_id,
            ddl_statement: ddl_statement.into(),
            id,
            schema_id,
            table_name: table_name.into(),
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for IcebergTableMetadata {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("created_at")?;
        let field_1 = fields.required("creator_id")?;
        let field_2 = fields.required("ddl_statement")?;
        let field_3 = fields.required("id")?;
        let field_4 = fields.required("schema_id")?;
        let field_5 = fields.required("table_name")?;
        let field_6 = fields.required("updated_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            created_at: field_0,
            creator_id: field_1,
            ddl_statement: field_2,
            id: field_3,
            schema_id: field_4,
            table_name: field_5,
            updated_at: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for IcebergTableMetadata {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("created_at", &self.created_at)?;
        out.put("creator_id", &self.creator_id)?;
        out.put("ddl_statement", &self.ddl_statement)?;
        out.put("id", &self.id)?;
        out.put("schema_id", &self.schema_id)?;
        out.put("table_name", &self.table_name)?;
        out.put("updated_at", &self.updated_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for IcebergTableMetadata {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for IcebergTableMetadata {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
