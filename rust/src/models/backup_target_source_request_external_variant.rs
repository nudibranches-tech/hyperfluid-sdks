// this file is @generated

/// Caller supplies a fully-formed S3 endpoint and pre-existing
/// control-plane secrets. Used for external backends (AWS, etc.).
#[derive(Clone, Debug, PartialEq)]
pub struct BackupTargetSourceRequestExternalVariant {
    /// Name of the control-plane secret holding the S3 access key id.
    pub access_key_secret_name: String,

    /// Bucket + prefix (e.g. "s3://backups/").
    pub destination_path: String,

    /// S3-compatible endpoint URL (e.g. "https://s3.eu-west-3.amazonaws.com").
    pub endpoint_url: String,

    pub mode: String,

    /// Name of the control-plane secret holding the S3 secret access key.
    pub secret_access_key_secret_name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BackupTargetSourceRequestExternalVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        access_key_secret_name: impl Into<String>,
        destination_path: impl Into<String>,
        endpoint_url: impl Into<String>,
        secret_access_key_secret_name: impl Into<String>,
    ) -> Self {
        Self {
            access_key_secret_name: access_key_secret_name.into(),
            destination_path: destination_path.into(),
            endpoint_url: endpoint_url.into(),
            mode: "external".into(),
            secret_access_key_secret_name: secret_access_key_secret_name.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for BackupTargetSourceRequestExternalVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("access_key_secret_name")?;
        let field_1 = fields.required("destination_path")?;
        let field_2 = fields.required("endpoint_url")?;
        let field_3 = fields.required("mode")?;
        let field_4 = fields.required("secret_access_key_secret_name")?;
        let rest = fields.rest()?;
        Ok(Self {
            access_key_secret_name: field_0,
            destination_path: field_1,
            endpoint_url: field_2,
            mode: field_3,
            secret_access_key_secret_name: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for BackupTargetSourceRequestExternalVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("access_key_secret_name", &self.access_key_secret_name)?;
        out.put("destination_path", &self.destination_path)?;
        out.put("endpoint_url", &self.endpoint_url)?;
        out.put("mode", &self.mode)?;
        out.put(
            "secret_access_key_secret_name",
            &self.secret_access_key_secret_name,
        )?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for BackupTargetSourceRequestExternalVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for BackupTargetSourceRequestExternalVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
