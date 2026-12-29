// this file is @generated
use super::{
    iceberg_column_definition::IcebergColumnDefinition, medallion_tier::MedallionTier, value::Value,
};

/// Request to create an Iceberg table. `columns` is required: a request without it gets a 400.
#[derive(Clone, Debug, PartialEq)]
pub struct CreateIcebergTableMetadataRequest {
    pub columns: Option<Option<Vec<IcebergColumnDefinition>>>,

    /// Ignored: the DDL is rendered from `columns`.
    #[deprecated]
    pub ddl_statement: Option<Option<String>>,

    pub description: String,

    pub medallion_tier: Option<Option<MedallionTier>>,

    pub partition_by: Option<Option<Vec<String>>>,

    pub primary_key: Option<Option<Vec<String>>>,

    /// The schema's `id` as listed. The nil id listed for a schema the console
    /// never registered is accepted along with `schema_name`.
    pub schema_id: uuid::Uuid,

    /// Required when `schema_id` is nil, ignored otherwise.
    pub schema_name: Option<Option<String>>,

    pub sort_order: Option<Option<Vec<String>>>,

    pub table_name: String,

    pub table_properties: Option<Option<Value>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateIcebergTableMetadataRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        description: impl Into<String>,
        schema_id: uuid::Uuid,
        table_name: impl Into<String>,
    ) -> Self {
        #[allow(deprecated)]
        Self {
            columns: None,
            ddl_statement: None,
            description: description.into(),
            medallion_tier: None,
            partition_by: None,
            primary_key: None,
            schema_id,
            schema_name: None,
            sort_order: None,
            table_name: table_name.into(),
            table_properties: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `columns`.
    #[must_use]
    pub fn columns(mut self, columns: impl Into<Vec<IcebergColumnDefinition>>) -> Self {
        self.columns = Some(Some(columns.into()));
        self
    }

    /// Sends `columns` as `null`, clearing it.
    #[must_use]
    pub fn clear_columns(mut self) -> Self {
        self.columns = Some(None);
        self
    }

    /// Sets `ddl_statement`.
    #[must_use]
    #[deprecated]
    #[allow(deprecated)]
    pub fn ddl_statement(mut self, ddl_statement: impl Into<String>) -> Self {
        self.ddl_statement = Some(Some(ddl_statement.into()));
        self
    }

    /// Sends `ddl_statement` as `null`, clearing it.
    #[must_use]
    #[deprecated]
    #[allow(deprecated)]
    pub fn clear_ddl_statement(mut self) -> Self {
        self.ddl_statement = Some(None);
        self
    }

    /// Sets `medallion_tier`.
    #[must_use]
    pub fn medallion_tier(mut self, medallion_tier: impl Into<MedallionTier>) -> Self {
        self.medallion_tier = Some(Some(medallion_tier.into()));
        self
    }

    /// Sends `medallion_tier` as `null`, clearing it.
    #[must_use]
    pub fn clear_medallion_tier(mut self) -> Self {
        self.medallion_tier = Some(None);
        self
    }

    /// Sets `partition_by`.
    #[must_use]
    pub fn partition_by(mut self, partition_by: impl Into<Vec<String>>) -> Self {
        self.partition_by = Some(Some(partition_by.into()));
        self
    }

    /// Sends `partition_by` as `null`, clearing it.
    #[must_use]
    pub fn clear_partition_by(mut self) -> Self {
        self.partition_by = Some(None);
        self
    }

    /// Sets `primary_key`.
    #[must_use]
    pub fn primary_key(mut self, primary_key: impl Into<Vec<String>>) -> Self {
        self.primary_key = Some(Some(primary_key.into()));
        self
    }

    /// Sends `primary_key` as `null`, clearing it.
    #[must_use]
    pub fn clear_primary_key(mut self) -> Self {
        self.primary_key = Some(None);
        self
    }

    /// Sets `schema_name`.
    #[must_use]
    pub fn schema_name(mut self, schema_name: impl Into<String>) -> Self {
        self.schema_name = Some(Some(schema_name.into()));
        self
    }

    /// Sends `schema_name` as `null`, clearing it.
    #[must_use]
    pub fn clear_schema_name(mut self) -> Self {
        self.schema_name = Some(None);
        self
    }

    /// Sets `sort_order`.
    #[must_use]
    pub fn sort_order(mut self, sort_order: impl Into<Vec<String>>) -> Self {
        self.sort_order = Some(Some(sort_order.into()));
        self
    }

    /// Sends `sort_order` as `null`, clearing it.
    #[must_use]
    pub fn clear_sort_order(mut self) -> Self {
        self.sort_order = Some(None);
        self
    }

    /// Sets `table_properties`.
    #[must_use]
    pub fn table_properties(mut self, table_properties: impl Into<Value>) -> Self {
        self.table_properties = Some(Some(table_properties.into()));
        self
    }

    /// Sends `table_properties` as `null`, clearing it.
    #[must_use]
    pub fn clear_table_properties(mut self) -> Self {
        self.table_properties = Some(None);
        self
    }
}

#[allow(deprecated)]
impl crate::models::codec::Decode for CreateIcebergTableMetadataRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("columns")?;
        let field_1 = fields.nullable("ddl_statement")?;
        let field_2 = fields.required("description")?;
        let field_3 = fields.nullable("medallion_tier")?;
        let field_4 = fields.nullable("partition_by")?;
        let field_5 = fields.nullable("primary_key")?;
        let field_6 = fields.required("schema_id")?;
        let field_7 = fields.nullable("schema_name")?;
        let field_8 = fields.nullable("sort_order")?;
        let field_9 = fields.required("table_name")?;
        let field_10 = fields.nullable("table_properties")?;
        let rest = fields.rest()?;
        Ok(Self {
            columns: field_0,
            ddl_statement: field_1,
            description: field_2,
            medallion_tier: field_3,
            partition_by: field_4,
            primary_key: field_5,
            schema_id: field_6,
            schema_name: field_7,
            sort_order: field_8,
            table_name: field_9,
            table_properties: field_10,
            extra: rest,
        })
    }
}

#[allow(deprecated)]
impl crate::models::codec::Encode for CreateIcebergTableMetadataRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "columns", &self.columns)?;
        crate::models::codec::put_some(out, "ddl_statement", &self.ddl_statement)?;
        out.put("description", &self.description)?;
        crate::models::codec::put_some(out, "medallion_tier", &self.medallion_tier)?;
        crate::models::codec::put_some(out, "partition_by", &self.partition_by)?;
        crate::models::codec::put_some(out, "primary_key", &self.primary_key)?;
        out.put("schema_id", &self.schema_id)?;
        crate::models::codec::put_some(out, "schema_name", &self.schema_name)?;
        crate::models::codec::put_some(out, "sort_order", &self.sort_order)?;
        out.put("table_name", &self.table_name)?;
        crate::models::codec::put_some(out, "table_properties", &self.table_properties)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateIcebergTableMetadataRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateIcebergTableMetadataRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
