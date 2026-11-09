// this file is @generated
use super::{
    health_thresholds::HealthThresholds, iceberg_health_summary::IcebergHealthSummary,
    iceberg_table_health::IcebergTableHealth,
};

/// The health list, plus the verdict of the catalog as a whole.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct IcebergHealthReport {
    pub summary: IcebergHealthSummary,

    /// Worst first, then stalest — the order someone reading top-down wants.
    pub tables: Vec<IcebergTableHealth>,

    pub thresholds: HealthThresholds,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl IcebergHealthReport {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        summary: IcebergHealthSummary,
        tables: Vec<IcebergTableHealth>,
        thresholds: HealthThresholds,
    ) -> Self {
        Self {
            summary,
            tables,
            thresholds,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for IcebergHealthReport {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("summary")?;
        let field_1 = fields.required("tables")?;
        let field_2 = fields.required("thresholds")?;
        let rest = fields.rest()?;
        Ok(Self {
            summary: field_0,
            tables: field_1,
            thresholds: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for IcebergHealthReport {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("summary", &self.summary)?;
        out.put("tables", &self.tables)?;
        out.put("thresholds", &self.thresholds)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for IcebergHealthReport {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for IcebergHealthReport {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
