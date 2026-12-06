// this file is @generated
use super::secret_ref::SecretRef;

/// What a pipeline's `external_s3` block says, minus the prefix field, plus the
/// prefix the probe lists under.
#[derive(Clone, Debug, PartialEq)]
pub struct TestS3ConnectionRequest {
    /// Bucket name on the external server.
    pub bucket_name: String,

    pub credentials_secret: SecretRef,

    /// Base URL of the S3 API, for example `https://s3.example.com`. `https`
    /// only unless the console allows insecure endpoints; never a host inside
    /// the cluster, a loopback or a link-local address.
    pub endpoint: String,

    /// Address the bucket as `endpoint/bucket` instead of `bucket.endpoint`.
    /// Defaults to `true`.
    pub path_style: Option<Option<bool>>,

    /// SigV4 signing region. Defaults to `us-east-1`.
    pub region: Option<Option<String>>,

    /// Prefix to list under. The probe asks for one key at most.
    pub prefix: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TestS3ConnectionRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        bucket_name: impl Into<String>,
        credentials_secret: SecretRef,
        endpoint: impl Into<String>,
    ) -> Self {
        Self {
            bucket_name: bucket_name.into(),
            credentials_secret,
            endpoint: endpoint.into(),
            path_style: None,
            region: None,
            prefix: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `path_style`.
    #[must_use]
    pub fn path_style(mut self, path_style: impl Into<bool>) -> Self {
        self.path_style = Some(Some(path_style.into()));
        self
    }

    /// Sends `path_style` as `null`, clearing it.
    #[must_use]
    pub fn clear_path_style(mut self) -> Self {
        self.path_style = Some(None);
        self
    }

    /// Sets `region`.
    #[must_use]
    pub fn region(mut self, region: impl Into<String>) -> Self {
        self.region = Some(Some(region.into()));
        self
    }

    /// Sends `region` as `null`, clearing it.
    #[must_use]
    pub fn clear_region(mut self) -> Self {
        self.region = Some(None);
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
}

impl crate::models::codec::Decode for TestS3ConnectionRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("bucket_name")?;
        let field_1 = fields.required("credentials_secret")?;
        let field_2 = fields.required("endpoint")?;
        let field_3 = fields.nullable("path_style")?;
        let field_4 = fields.nullable("region")?;
        let field_5 = fields.nullable("prefix")?;
        let rest = fields.rest()?;
        Ok(Self {
            bucket_name: field_0,
            credentials_secret: field_1,
            endpoint: field_2,
            path_style: field_3,
            region: field_4,
            prefix: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for TestS3ConnectionRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("bucket_name", &self.bucket_name)?;
        out.put("credentials_secret", &self.credentials_secret)?;
        out.put("endpoint", &self.endpoint)?;
        crate::models::codec::put_some(out, "path_style", &self.path_style)?;
        crate::models::codec::put_some(out, "region", &self.region)?;
        crate::models::codec::put_some(out, "prefix", &self.prefix)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for TestS3ConnectionRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for TestS3ConnectionRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
