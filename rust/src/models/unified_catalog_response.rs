// this file is @generated
use super::table_data_product_response::TableDataProductResponse;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct UnifiedCatalogResponse {
    pub by_catalog: std::collections::HashMap<String, Vec<String>>,

    pub by_data_dock: std::collections::HashMap<String, Vec<String>>,

    pub by_schema: std::collections::HashMap<String, Vec<String>>,

    pub data_dock_counts: std::collections::HashMap<String, i32>,

    pub last_updated: chrono::DateTime<chrono::Utc>,

    pub search_index: std::collections::HashMap<String, Vec<String>>,

    pub tables: std::collections::HashMap<String, TableDataProductResponse>,

    pub total_count: i32,

    /// Docks left out because their policy engine could not say what the caller may see.
    pub unavailable_data_docks: Option<Vec<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UnifiedCatalogResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        by_catalog: std::collections::HashMap<String, Vec<String>>,
        by_data_dock: std::collections::HashMap<String, Vec<String>>,
        by_schema: std::collections::HashMap<String, Vec<String>>,
        data_dock_counts: std::collections::HashMap<String, i32>,
        last_updated: chrono::DateTime<chrono::Utc>,
        search_index: std::collections::HashMap<String, Vec<String>>,
        tables: std::collections::HashMap<String, TableDataProductResponse>,
        total_count: i32,
    ) -> Self {
        Self {
            by_catalog,
            by_data_dock,
            by_schema,
            data_dock_counts,
            last_updated,
            search_index,
            tables,
            total_count,
            unavailable_data_docks: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for UnifiedCatalogResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("by_catalog")?;
        let field_1 = fields.required("by_data_dock")?;
        let field_2 = fields.required("by_schema")?;
        let field_3 = fields.required("data_dock_counts")?;
        let field_4 = fields.required("last_updated")?;
        let field_5 = fields.required("search_index")?;
        let field_6 = fields.required("tables")?;
        let field_7 = fields.required("total_count")?;
        let field_8 = fields.optional("unavailable_data_docks")?;
        let rest = fields.rest()?;
        Ok(Self {
            by_catalog: field_0,
            by_data_dock: field_1,
            by_schema: field_2,
            data_dock_counts: field_3,
            last_updated: field_4,
            search_index: field_5,
            tables: field_6,
            total_count: field_7,
            unavailable_data_docks: field_8,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UnifiedCatalogResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("by_catalog", &self.by_catalog)?;
        out.put("by_data_dock", &self.by_data_dock)?;
        out.put("by_schema", &self.by_schema)?;
        out.put("data_dock_counts", &self.data_dock_counts)?;
        out.put("last_updated", &self.last_updated)?;
        out.put("search_index", &self.search_index)?;
        out.put("tables", &self.tables)?;
        out.put("total_count", &self.total_count)?;
        crate::models::codec::put_some(
            out,
            "unavailable_data_docks",
            &self.unavailable_data_docks,
        )?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UnifiedCatalogResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UnifiedCatalogResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
