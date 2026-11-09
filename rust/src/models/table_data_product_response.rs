// this file is @generated
use super::table_column_response::TableColumnResponse;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct TableDataProductResponse {
    pub catalog_name: String,

    pub column_count: i32,

    pub columns: Vec<TableColumnResponse>,

    pub data_dock_host: String,

    pub data_dock_id: String,

    pub data_dock_name: String,

    pub data_dock_port: i32,

    pub data_dock_type: String,

    pub id: String,

    pub last_refreshed: Option<chrono::DateTime<chrono::Utc>>,

    pub schema_name: String,

    pub status: String,

    pub table_name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TableDataProductResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        catalog_name: impl Into<String>,
        column_count: i32,
        columns: Vec<TableColumnResponse>,
        data_dock_host: impl Into<String>,
        data_dock_id: impl Into<String>,
        data_dock_name: impl Into<String>,
        data_dock_port: i32,
        data_dock_type: impl Into<String>,
        id: impl Into<String>,
        schema_name: impl Into<String>,
        status: impl Into<String>,
        table_name: impl Into<String>,
    ) -> Self {
        Self {
            catalog_name: catalog_name.into(),
            column_count,
            columns,
            data_dock_host: data_dock_host.into(),
            data_dock_id: data_dock_id.into(),
            data_dock_name: data_dock_name.into(),
            data_dock_port,
            data_dock_type: data_dock_type.into(),
            id: id.into(),
            last_refreshed: None,
            schema_name: schema_name.into(),
            status: status.into(),
            table_name: table_name.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for TableDataProductResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("catalog_name")?;
        let field_1 = fields.required("column_count")?;
        let field_2 = fields.required("columns")?;
        let field_3 = fields.required("data_dock_host")?;
        let field_4 = fields.required("data_dock_id")?;
        let field_5 = fields.required("data_dock_name")?;
        let field_6 = fields.required("data_dock_port")?;
        let field_7 = fields.required("data_dock_type")?;
        let field_8 = fields.required("id")?;
        let field_9 = fields.optional("last_refreshed")?;
        let field_10 = fields.required("schema_name")?;
        let field_11 = fields.required("status")?;
        let field_12 = fields.required("table_name")?;
        let rest = fields.rest()?;
        Ok(Self {
            catalog_name: field_0,
            column_count: field_1,
            columns: field_2,
            data_dock_host: field_3,
            data_dock_id: field_4,
            data_dock_name: field_5,
            data_dock_port: field_6,
            data_dock_type: field_7,
            id: field_8,
            last_refreshed: field_9,
            schema_name: field_10,
            status: field_11,
            table_name: field_12,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for TableDataProductResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("catalog_name", &self.catalog_name)?;
        out.put("column_count", &self.column_count)?;
        out.put("columns", &self.columns)?;
        out.put("data_dock_host", &self.data_dock_host)?;
        out.put("data_dock_id", &self.data_dock_id)?;
        out.put("data_dock_name", &self.data_dock_name)?;
        out.put("data_dock_port", &self.data_dock_port)?;
        out.put("data_dock_type", &self.data_dock_type)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "last_refreshed", &self.last_refreshed)?;
        out.put("schema_name", &self.schema_name)?;
        out.put("status", &self.status)?;
        out.put("table_name", &self.table_name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for TableDataProductResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for TableDataProductResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
