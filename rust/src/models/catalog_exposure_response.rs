// this file is @generated
use super::{catalog_exposure_table_entry::CatalogExposureTableEntry, exposure_mode::ExposureMode};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CatalogExposureResponse {
    pub exposed_tables: i32,

    pub exposure_mode: ExposureMode,

    /// Tables known from the last Trino introspection (unfiltered).
    pub tables: Vec<CatalogExposureTableEntry>,

    pub total_tables: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CatalogExposureResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        exposed_tables: i32,
        exposure_mode: impl Into<ExposureMode>,
        tables: Vec<CatalogExposureTableEntry>,
        total_tables: i32,
    ) -> Self {
        Self {
            exposed_tables,
            exposure_mode: exposure_mode.into(),
            tables,
            total_tables,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CatalogExposureResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("exposed_tables")?;
        let field_1 = fields.required("exposure_mode")?;
        let field_2 = fields.required("tables")?;
        let field_3 = fields.required("total_tables")?;
        let rest = fields.rest()?;
        Ok(Self {
            exposed_tables: field_0,
            exposure_mode: field_1,
            tables: field_2,
            total_tables: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CatalogExposureResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("exposed_tables", &self.exposed_tables)?;
        out.put("exposure_mode", &self.exposure_mode)?;
        out.put("tables", &self.tables)?;
        out.put("total_tables", &self.total_tables)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CatalogExposureResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CatalogExposureResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
