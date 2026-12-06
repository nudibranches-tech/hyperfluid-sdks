// this file is @generated
use super::secret_ref::SecretRef;

/// A bucket on an S3-compatible server outside this environment, reached
/// with a key the caller stored as a `json` secret.
#[derive(Clone, Debug, PartialEq)]
pub struct InboundEmailDestinationConfigExternalS3Variant {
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

    /// Optional prefix path within the destination bucket
    pub destination_prefix: Option<String>,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl InboundEmailDestinationConfigExternalS3Variant {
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
            destination_prefix: None,
            r#type: "external_s3".into(),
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

    /// Sets `destination_prefix`.
    #[must_use]
    pub fn destination_prefix(mut self, destination_prefix: impl Into<String>) -> Self {
        self.destination_prefix = Some(destination_prefix.into());
        self
    }
}

impl crate::models::codec::Decode for InboundEmailDestinationConfigExternalS3Variant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("bucket_name")?;
        let field_1 = fields.required("credentials_secret")?;
        let field_2 = fields.required("endpoint")?;
        let field_3 = fields.optional("path_style")?;
        let field_4 = fields.optional("region")?;
        let field_5 = fields.optional("destination_prefix")?;
        let field_6 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            bucket_name: field_0,
            credentials_secret: field_1,
            endpoint: field_2,
            path_style: field_3,
            region: field_4,
            destination_prefix: field_5,
            r#type: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for InboundEmailDestinationConfigExternalS3Variant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("bucket_name", &self.bucket_name)?;
        out.put("credentials_secret", &self.credentials_secret)?;
        out.put("endpoint", &self.endpoint)?;
        crate::models::codec::put_some(out, "path_style", &self.path_style)?;
        crate::models::codec::put_some(out, "region", &self.region)?;
        crate::models::codec::put_some(out, "destination_prefix", &self.destination_prefix)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for InboundEmailDestinationConfigExternalS3Variant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for InboundEmailDestinationConfigExternalS3Variant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
