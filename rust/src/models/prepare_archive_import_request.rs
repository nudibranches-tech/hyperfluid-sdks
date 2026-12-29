// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct PrepareArchiveImportRequest {
    /// Staging bucket the archive object is uploaded to (same Harbor). Absent:
    /// the environment's transit space.
    pub destination_bucket_name: Option<Option<String>>,

    /// The name of the archive file.
    pub destination_file_name: String,

    /// Optional path prefix within the staging bucket. Refused with transit.
    pub destination_file_path: Option<Option<String>>,

    /// The size of the file in bytes — determines the upload strategy.
    pub file_size: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PrepareArchiveImportRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(destination_file_name: impl Into<String>, file_size: i64) -> Self {
        Self {
            destination_bucket_name: None,
            destination_file_name: destination_file_name.into(),
            destination_file_path: None,
            file_size,
            extra: serde_json::Map::new(),
        }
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

    /// Sets `destination_file_path`.
    #[must_use]
    pub fn destination_file_path(mut self, destination_file_path: impl Into<String>) -> Self {
        self.destination_file_path = Some(Some(destination_file_path.into()));
        self
    }

    /// Sends `destination_file_path` as `null`, clearing it.
    #[must_use]
    pub fn clear_destination_file_path(mut self) -> Self {
        self.destination_file_path = Some(None);
        self
    }
}

impl crate::models::codec::Decode for PrepareArchiveImportRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("destination_bucket_name")?;
        let field_1 = fields.required("destination_file_name")?;
        let field_2 = fields.nullable("destination_file_path")?;
        let field_3 = fields.required("file_size")?;
        let rest = fields.rest()?;
        Ok(Self {
            destination_bucket_name: field_0,
            destination_file_name: field_1,
            destination_file_path: field_2,
            file_size: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PrepareArchiveImportRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(
            out,
            "destination_bucket_name",
            &self.destination_bucket_name,
        )?;
        out.put("destination_file_name", &self.destination_file_name)?;
        crate::models::codec::put_some(out, "destination_file_path", &self.destination_file_path)?;
        out.put("file_size", &self.file_size)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PrepareArchiveImportRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PrepareArchiveImportRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
