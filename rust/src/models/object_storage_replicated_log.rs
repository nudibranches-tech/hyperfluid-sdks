// this file is @generated

/// Audit payload for one bucket of one replication run: who read (the
/// Replication Manager's principal), which bucket, what reached the backup
/// target and when; never an object key, its content or a credential.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ObjectStorageReplicatedLog {
    /// `<namespace>/<HFBucket name>`, or the audit lakehouse bucket's name.
    pub bucket: String,

    pub bytes_copied: i64,

    /// Every step ran without a failure before the run's deadline.
    pub complete: bool,

    /// The copy holds every object written before this, when `complete`.
    pub consistent_as_of: Option<chrono::DateTime<chrono::Utc>>,

    pub delete_markers: i64,

    /// A failure was a 403: something denies the principal this bucket.
    pub denied: bool,

    pub failures: i64,

    pub finished_at: chrono::DateTime<chrono::Utc>,

    pub objects_copied: i64,

    /// Always [`OBJECT_REPLICATION_PRINCIPAL`].
    pub principal: String,

    /// The run's Job name.
    pub run: String,

    pub started_at: chrono::DateTime<chrono::Utc>,

    pub zone: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ObjectStorageReplicatedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        bucket: impl Into<String>,
        bytes_copied: i64,
        complete: bool,
        delete_markers: i64,
        denied: bool,
        failures: i64,
        finished_at: chrono::DateTime<chrono::Utc>,
        objects_copied: i64,
        principal: impl Into<String>,
        run: impl Into<String>,
        started_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            bucket: bucket.into(),
            bytes_copied,
            complete,
            consistent_as_of: None,
            delete_markers,
            denied,
            failures,
            finished_at,
            objects_copied,
            principal: principal.into(),
            run: run.into(),
            started_at,
            zone: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ObjectStorageReplicatedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("bucket")?;
        let field_1 = fields.required("bytes_copied")?;
        let field_2 = fields.required("complete")?;
        let field_3 = fields.optional("consistent_as_of")?;
        let field_4 = fields.required("delete_markers")?;
        let field_5 = fields.required("denied")?;
        let field_6 = fields.required("failures")?;
        let field_7 = fields.required("finished_at")?;
        let field_8 = fields.required("objects_copied")?;
        let field_9 = fields.required("principal")?;
        let field_10 = fields.required("run")?;
        let field_11 = fields.required("started_at")?;
        let field_12 = fields.optional("zone")?;
        let rest = fields.rest()?;
        Ok(Self {
            bucket: field_0,
            bytes_copied: field_1,
            complete: field_2,
            consistent_as_of: field_3,
            delete_markers: field_4,
            denied: field_5,
            failures: field_6,
            finished_at: field_7,
            objects_copied: field_8,
            principal: field_9,
            run: field_10,
            started_at: field_11,
            zone: field_12,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ObjectStorageReplicatedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("bucket", &self.bucket)?;
        out.put("bytes_copied", &self.bytes_copied)?;
        out.put("complete", &self.complete)?;
        crate::models::codec::put_some(out, "consistent_as_of", &self.consistent_as_of)?;
        out.put("delete_markers", &self.delete_markers)?;
        out.put("denied", &self.denied)?;
        out.put("failures", &self.failures)?;
        out.put("finished_at", &self.finished_at)?;
        out.put("objects_copied", &self.objects_copied)?;
        out.put("principal", &self.principal)?;
        out.put("run", &self.run)?;
        out.put("started_at", &self.started_at)?;
        crate::models::codec::put_some(out, "zone", &self.zone)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ObjectStorageReplicatedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ObjectStorageReplicatedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
