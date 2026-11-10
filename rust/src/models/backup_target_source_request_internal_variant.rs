// this file is @generated

/// Backup written to a bucket of this environment, on whichever storage
/// backend the bucket lives. The operator resolves the endpoint, bucket
/// name, and credentials at reconcile time, through the bucket's own
/// storage gateway. The bucket must already exist, belong to this
/// environment, and sit on a backend the organization's grant covers for
/// it (403 otherwise).
#[derive(Clone, Debug, PartialEq)]
pub struct BackupTargetSourceRequestInternalVariant {
    /// The bucket's object name (e.g. `"my-harbor-backup"`), as the
    /// bucket routes and `HFBucket` name it. The bucket must already exist.
    pub bucket_name: String,

    pub mode: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BackupTargetSourceRequestInternalVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(bucket_name: impl Into<String>) -> Self {
        Self {
            bucket_name: bucket_name.into(),
            mode: "internal".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for BackupTargetSourceRequestInternalVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("bucket_name")?;
        let field_1 = fields.required("mode")?;
        let rest = fields.rest()?;
        Ok(Self {
            bucket_name: field_0,
            mode: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for BackupTargetSourceRequestInternalVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("bucket_name", &self.bucket_name)?;
        out.put("mode", &self.mode)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for BackupTargetSourceRequestInternalVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for BackupTargetSourceRequestInternalVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
