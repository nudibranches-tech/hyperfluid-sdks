// this file is @generated

/// Audit payload for one usage sweep over one organization's buckets on one
/// backend. It names who read (the collector's principal), where (the
/// backend and its driver), how much (buckets read, and those whose read
/// failed) and when; never a bucket's content, key or credential.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ObjectStorageUsageCollectedLog {
    /// The `ObjectStorageBackend` (the zone id) the buckets live on.
    pub backend: String,

    /// Buckets whose read failed (nothing recorded for them this sweep).
    pub buckets_failed: i32,

    /// Buckets whose usage was read and recorded.
    pub buckets_read: i32,

    /// `cephRgw` or `s3`.
    pub driver: String,

    pub finished_at: chrono::DateTime<chrono::Utc>,

    /// Always [`OBJECT_STORAGE_USAGE_COLLECTOR_PRINCIPAL`].
    pub principal: String,

    pub started_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ObjectStorageUsageCollectedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        backend: impl Into<String>,
        buckets_failed: i32,
        buckets_read: i32,
        driver: impl Into<String>,
        finished_at: chrono::DateTime<chrono::Utc>,
        principal: impl Into<String>,
        started_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            backend: backend.into(),
            buckets_failed,
            buckets_read,
            driver: driver.into(),
            finished_at,
            principal: principal.into(),
            started_at,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ObjectStorageUsageCollectedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("backend")?;
        let field_1 = fields.required("buckets_failed")?;
        let field_2 = fields.required("buckets_read")?;
        let field_3 = fields.required("driver")?;
        let field_4 = fields.required("finished_at")?;
        let field_5 = fields.required("principal")?;
        let field_6 = fields.required("started_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            backend: field_0,
            buckets_failed: field_1,
            buckets_read: field_2,
            driver: field_3,
            finished_at: field_4,
            principal: field_5,
            started_at: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ObjectStorageUsageCollectedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("backend", &self.backend)?;
        out.put("buckets_failed", &self.buckets_failed)?;
        out.put("buckets_read", &self.buckets_read)?;
        out.put("driver", &self.driver)?;
        out.put("finished_at", &self.finished_at)?;
        out.put("principal", &self.principal)?;
        out.put("started_at", &self.started_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ObjectStorageUsageCollectedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ObjectStorageUsageCollectedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
