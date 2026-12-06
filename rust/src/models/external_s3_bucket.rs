// this file is @generated
use super::secret_ref::SecretRef;

/// A bucket on an S3-compatible server outside this environment.
///
/// Shared by every bucket enum's `ExternalS3` variant and flattened into it, so
/// the wire shape is one flat object whose prefix field keeps the name its enum
/// already uses. The access key is never carried here: `credentials_secret`
/// names a `json` secret of the pipeline's own organization holding
/// `{"access_key_id": "...", "secret_access_key": "..."}`, which the operator
/// resolves at reconcile time.
#[derive(Clone, Debug, PartialEq)]
pub struct ExternalS3Bucket {
    /// Bucket name on the external server.
    pub bucket_name: String,

    pub credentials_secret: SecretRef,

    /// Base URL of the S3 API, for example `https://s3.example.com`. `https`
    /// only unless the console allows insecure endpoints; never a host inside
    /// the cluster, a loopback or a link-local address.
    pub endpoint: String,

    /// Address the bucket as `endpoint/bucket` instead of `bucket.endpoint`.
    /// Defaults to `true`.
    pub path_style: Option<bool>,

    /// SigV4 signing region. Defaults to `us-east-1`.
    pub region: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ExternalS3Bucket {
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
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `path_style`.
    #[must_use]
    pub fn path_style(mut self, path_style: impl Into<bool>) -> Self {
        self.path_style = Some(path_style.into());
        self
    }

    /// Sets `region`.
    #[must_use]
    pub fn region(mut self, region: impl Into<String>) -> Self {
        self.region = Some(region.into());
        self
    }
}

impl crate::models::codec::Decode for ExternalS3Bucket {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("bucket_name")?;
        let field_1 = fields.required("credentials_secret")?;
        let field_2 = fields.required("endpoint")?;
        let field_3 = fields.optional("path_style")?;
        let field_4 = fields.optional("region")?;
        let rest = fields.rest()?;
        Ok(Self {
            bucket_name: field_0,
            credentials_secret: field_1,
            endpoint: field_2,
            path_style: field_3,
            region: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ExternalS3Bucket {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("bucket_name", &self.bucket_name)?;
        out.put("credentials_secret", &self.credentials_secret)?;
        out.put("endpoint", &self.endpoint)?;
        crate::models::codec::put_some(out, "path_style", &self.path_style)?;
        crate::models::codec::put_some(out, "region", &self.region)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ExternalS3Bucket {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ExternalS3Bucket {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
