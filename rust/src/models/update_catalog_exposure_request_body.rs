// this file is @generated
use super::{exposed_table_ref::ExposedTableRef, exposure_mode::ExposureMode};

#[derive(Clone, Debug, PartialEq)]
pub struct UpdateCatalogExposureRequestBody {
    pub exposure_mode: ExposureMode,

    /// Allowlist applied when `exposure_mode` is `selected`; ignored (and
    /// cleared) when `all`.
    pub tables: Option<Vec<ExposedTableRef>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateCatalogExposureRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(exposure_mode: impl Into<ExposureMode>) -> Self {
        Self {
            exposure_mode: exposure_mode.into(),
            tables: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `tables`.
    #[must_use]
    pub fn tables(mut self, tables: impl Into<Vec<ExposedTableRef>>) -> Self {
        self.tables = Some(tables.into());
        self
    }
}

impl crate::models::codec::Decode for UpdateCatalogExposureRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("exposure_mode")?;
        let field_1 = fields.optional("tables")?;
        let rest = fields.rest()?;
        Ok(Self {
            exposure_mode: field_0,
            tables: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdateCatalogExposureRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("exposure_mode", &self.exposure_mode)?;
        crate::models::codec::put_some(out, "tables", &self.tables)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpdateCatalogExposureRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdateCatalogExposureRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
