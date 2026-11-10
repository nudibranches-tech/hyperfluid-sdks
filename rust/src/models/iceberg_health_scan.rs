// this file is @generated

/// One sweep of a catalog.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct IcebergHealthScan {
    pub completed_at: Option<chrono::DateTime<chrono::Utc>>,

    pub data_container_id: uuid::Uuid,

    pub error: Option<String>,

    pub id: uuid::Uuid,

    pub started_at: chrono::DateTime<chrono::Utc>,

    /// `running`, `Success`, `PartialFailure`, `Failed` or `Aborted`.
    pub status: String,

    pub tables_failed: i32,

    pub tables_scanned: i32,

    /// `None` until the sweep has finished listing the catalog.
    pub tables_total: Option<i32>,

    pub triggered_by: Option<uuid::Uuid>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl IcebergHealthScan {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        data_container_id: uuid::Uuid,
        id: uuid::Uuid,
        started_at: chrono::DateTime<chrono::Utc>,
        status: impl Into<String>,
        tables_failed: i32,
        tables_scanned: i32,
    ) -> Self {
        Self {
            completed_at: None,
            data_container_id,
            error: None,
            id,
            started_at,
            status: status.into(),
            tables_failed,
            tables_scanned,
            tables_total: None,
            triggered_by: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for IcebergHealthScan {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("completed_at")?;
        let field_1 = fields.required("data_container_id")?;
        let field_2 = fields.optional("error")?;
        let field_3 = fields.required("id")?;
        let field_4 = fields.required("started_at")?;
        let field_5 = fields.required("status")?;
        let field_6 = fields.required("tables_failed")?;
        let field_7 = fields.required("tables_scanned")?;
        let field_8 = fields.optional("tables_total")?;
        let field_9 = fields.optional("triggered_by")?;
        let rest = fields.rest()?;
        Ok(Self {
            completed_at: field_0,
            data_container_id: field_1,
            error: field_2,
            id: field_3,
            started_at: field_4,
            status: field_5,
            tables_failed: field_6,
            tables_scanned: field_7,
            tables_total: field_8,
            triggered_by: field_9,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for IcebergHealthScan {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "completed_at", &self.completed_at)?;
        out.put("data_container_id", &self.data_container_id)?;
        crate::models::codec::put_some(out, "error", &self.error)?;
        out.put("id", &self.id)?;
        out.put("started_at", &self.started_at)?;
        out.put("status", &self.status)?;
        out.put("tables_failed", &self.tables_failed)?;
        out.put("tables_scanned", &self.tables_scanned)?;
        crate::models::codec::put_some(out, "tables_total", &self.tables_total)?;
        crate::models::codec::put_some(out, "triggered_by", &self.triggered_by)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for IcebergHealthScan {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for IcebergHealthScan {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
