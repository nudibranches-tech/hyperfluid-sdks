// this file is @generated
use super::deduping_strategy::DedupingStrategy;

#[derive(Clone, Debug, PartialEq)]
pub struct ArchiveImportRequest {
    pub deduping_strategy: Option<Option<DedupingStrategy>>,

    /// Staging bucket the archive was uploaded to (from prepare); absent for a
    /// transit upload.
    pub destination_bucket_name: Option<Option<String>>,

    /// Full path to the uploaded archive (from the prepare response).
    pub file_path: String,

    /// Optional prefix files are extracted under in the target bucket.
    pub prefix: Option<Option<String>>,

    /// The transit upload reservation prepare returned; required for transit.
    pub upload_operation_id: Option<Option<uuid::Uuid>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ArchiveImportRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(file_path: impl Into<String>) -> Self {
        Self {
            deduping_strategy: None,
            destination_bucket_name: None,
            file_path: file_path.into(),
            prefix: None,
            upload_operation_id: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `deduping_strategy`.
    #[must_use]
    pub fn deduping_strategy(mut self, deduping_strategy: impl Into<DedupingStrategy>) -> Self {
        self.deduping_strategy = Some(Some(deduping_strategy.into()));
        self
    }

    /// Sends `deduping_strategy` as `null`, clearing it.
    #[must_use]
    pub fn clear_deduping_strategy(mut self) -> Self {
        self.deduping_strategy = Some(None);
        self
    }

    /// Sets `destination_bucket_name`.
    #[must_use]
    pub fn destination_bucket_name(mut self, destination_bucket_name: impl Into<String>) -> Self {
        self.destination_bucket_name = Some(Some(destination_bucket_name.into()));
        self
    }

    /// Sends `destination_bucket_name` as `null`, clearing it.
    #[must_use]
    pub fn clear_destination_bucket_name(mut self) -> Self {
        self.destination_bucket_name = Some(None);
        self
    }

    /// Sets `prefix`.
    #[must_use]
    pub fn prefix(mut self, prefix: impl Into<String>) -> Self {
        self.prefix = Some(Some(prefix.into()));
        self
    }

    /// Sends `prefix` as `null`, clearing it.
    #[must_use]
    pub fn clear_prefix(mut self) -> Self {
        self.prefix = Some(None);
        self
    }

    /// Sets `upload_operation_id`.
    #[must_use]
    pub fn upload_operation_id(mut self, upload_operation_id: impl Into<uuid::Uuid>) -> Self {
        self.upload_operation_id = Some(Some(upload_operation_id.into()));
        self
    }

    /// Sends `upload_operation_id` as `null`, clearing it.
    #[must_use]
    pub fn clear_upload_operation_id(mut self) -> Self {
        self.upload_operation_id = Some(None);
        self
    }
}

impl crate::models::codec::Decode for ArchiveImportRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("deduping_strategy")?;
        let field_1 = fields.nullable("destination_bucket_name")?;
        let field_2 = fields.required("file_path")?;
        let field_3 = fields.nullable("prefix")?;
        let field_4 = fields.nullable("upload_operation_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            deduping_strategy: field_0,
            destination_bucket_name: field_1,
            file_path: field_2,
            prefix: field_3,
            upload_operation_id: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ArchiveImportRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "deduping_strategy", &self.deduping_strategy)?;
        crate::models::codec::put_some(
            out,
            "destination_bucket_name",
            &self.destination_bucket_name,
        )?;
        out.put("file_path", &self.file_path)?;
        crate::models::codec::put_some(out, "prefix", &self.prefix)?;
        crate::models::codec::put_some(out, "upload_operation_id", &self.upload_operation_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ArchiveImportRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ArchiveImportRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
