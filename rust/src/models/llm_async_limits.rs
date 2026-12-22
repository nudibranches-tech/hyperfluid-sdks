// this file is @generated

/// The limits the plane runs under, as the console config holds them. Read-only here: the
/// console shows them next to the live counts. `Default` is the fallback values only.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct LlmAsyncLimits {
    pub max_batch_lines: i32,

    pub max_completion_window_hours: i32,

    pub max_file_bytes: i64,

    pub max_queued_items_per_org: i32,

    pub max_stored_bytes_per_org: i64,

    pub metadata_retention_days: i32,

    pub per_org_in_flight: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl LlmAsyncLimits {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        max_batch_lines: i32,
        max_completion_window_hours: i32,
        max_file_bytes: i64,
        max_queued_items_per_org: i32,
        max_stored_bytes_per_org: i64,
        metadata_retention_days: i32,
        per_org_in_flight: i32,
    ) -> Self {
        Self {
            max_batch_lines,
            max_completion_window_hours,
            max_file_bytes,
            max_queued_items_per_org,
            max_stored_bytes_per_org,
            metadata_retention_days,
            per_org_in_flight,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for LlmAsyncLimits {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("max_batch_lines")?;
        let field_1 = fields.required("max_completion_window_hours")?;
        let field_2 = fields.required("max_file_bytes")?;
        let field_3 = fields.required("max_queued_items_per_org")?;
        let field_4 = fields.required("max_stored_bytes_per_org")?;
        let field_5 = fields.required("metadata_retention_days")?;
        let field_6 = fields.required("per_org_in_flight")?;
        let rest = fields.rest()?;
        Ok(Self {
            max_batch_lines: field_0,
            max_completion_window_hours: field_1,
            max_file_bytes: field_2,
            max_queued_items_per_org: field_3,
            max_stored_bytes_per_org: field_4,
            metadata_retention_days: field_5,
            per_org_in_flight: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for LlmAsyncLimits {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("max_batch_lines", &self.max_batch_lines)?;
        out.put(
            "max_completion_window_hours",
            &self.max_completion_window_hours,
        )?;
        out.put("max_file_bytes", &self.max_file_bytes)?;
        out.put("max_queued_items_per_org", &self.max_queued_items_per_org)?;
        out.put("max_stored_bytes_per_org", &self.max_stored_bytes_per_org)?;
        out.put("metadata_retention_days", &self.metadata_retention_days)?;
        out.put("per_org_in_flight", &self.per_org_in_flight)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for LlmAsyncLimits {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for LlmAsyncLimits {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
