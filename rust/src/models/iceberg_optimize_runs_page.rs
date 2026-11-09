// this file is @generated
use super::iceberg_optimize_run::IcebergOptimizeRun;

/// One page of `GET /data-containers/{data_container_id}/optimize/history`.
///
/// Same pagination contract as `PipelinesPage` (`data`/`total`/`page`/`limit`).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct IcebergOptimizeRunsPage {
    /// Newest first. Each run comes without its heavy fields (`error_details`,
    /// `log_output` and `table_results` are `null`); the run's own route
    /// returns them.
    pub data: Vec<IcebergOptimizeRun>,

    /// Page size actually served.
    pub limit: i64,

    /// Zero-based page index actually served.
    pub page: i64,

    /// Every run of this catalog, ignoring `page`/`limit`.
    pub total: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl IcebergOptimizeRunsPage {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data: Vec<IcebergOptimizeRun>, limit: i64, page: i64, total: i64) -> Self {
        Self {
            data,
            limit,
            page,
            total,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for IcebergOptimizeRunsPage {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("data")?;
        let field_1 = fields.required("limit")?;
        let field_2 = fields.required("page")?;
        let field_3 = fields.required("total")?;
        let rest = fields.rest()?;
        Ok(Self {
            data: field_0,
            limit: field_1,
            page: field_2,
            total: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for IcebergOptimizeRunsPage {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("data", &self.data)?;
        out.put("limit", &self.limit)?;
        out.put("page", &self.page)?;
        out.put("total", &self.total)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for IcebergOptimizeRunsPage {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for IcebergOptimizeRunsPage {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
