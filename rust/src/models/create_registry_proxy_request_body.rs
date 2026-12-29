// this file is @generated
use super::{mirror_body::MirrorBody, workload_egress::WorkloadEgress};

#[derive(Clone, Debug, PartialEq)]
pub struct CreateRegistryProxyRequestBody {
    /// Name of a secret of the organization's secret manager holding the
    /// upstream credentials: a `json` secret `{"username": …, "password": …}`.
    /// The caller must be allowed to read it, and the upstream must be
    /// `https://`. Absent: anonymous pulls.
    pub credentials_secret: Option<Option<String>>,

    pub egress: Option<Option<WorkloadEgress>>,

    pub mirror: Option<Option<MirrorBody>>,

    /// Slug of the upstream within this registry (`dockerhub`, `ghcr`): the
    /// proxy is served under `…/proxy-<name>/`. Lowercase DNS label, at most 32
    /// characters, immutable.
    pub name: String,

    pub outbound_no_proxy: Option<Option<String>>,

    /// The site's outbound HTTP proxy, `http(s)://host:port`, no credentials.
    pub outbound_proxy_url: Option<Option<String>>,

    /// `https://` URL of the upstream registry API (`https://registry-1.docker.io`).
    pub remote_url: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateRegistryProxyRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>, remote_url: impl Into<String>) -> Self {
        Self {
            credentials_secret: None,
            egress: None,
            mirror: None,
            name: name.into(),
            outbound_no_proxy: None,
            outbound_proxy_url: None,
            remote_url: remote_url.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `credentials_secret`.
    #[must_use]
    pub fn credentials_secret(mut self, credentials_secret: impl Into<String>) -> Self {
        self.credentials_secret = Some(Some(credentials_secret.into()));
        self
    }

    /// Sends `credentials_secret` as `null`, clearing it.
    #[must_use]
    pub fn clear_credentials_secret(mut self) -> Self {
        self.credentials_secret = Some(None);
        self
    }

    /// Sets `egress`.
    #[must_use]
    pub fn egress(mut self, egress: impl Into<WorkloadEgress>) -> Self {
        self.egress = Some(Some(egress.into()));
        self
    }

    /// Sends `egress` as `null`, clearing it.
    #[must_use]
    pub fn clear_egress(mut self) -> Self {
        self.egress = Some(None);
        self
    }

    /// Sets `mirror`.
    #[must_use]
    pub fn mirror(mut self, mirror: impl Into<MirrorBody>) -> Self {
        self.mirror = Some(Some(mirror.into()));
        self
    }

    /// Sends `mirror` as `null`, clearing it.
    #[must_use]
    pub fn clear_mirror(mut self) -> Self {
        self.mirror = Some(None);
        self
    }

    /// Sets `outbound_no_proxy`.
    #[must_use]
    pub fn outbound_no_proxy(mut self, outbound_no_proxy: impl Into<String>) -> Self {
        self.outbound_no_proxy = Some(Some(outbound_no_proxy.into()));
        self
    }

    /// Sends `outbound_no_proxy` as `null`, clearing it.
    #[must_use]
    pub fn clear_outbound_no_proxy(mut self) -> Self {
        self.outbound_no_proxy = Some(None);
        self
    }

    /// Sets `outbound_proxy_url`.
    #[must_use]
    pub fn outbound_proxy_url(mut self, outbound_proxy_url: impl Into<String>) -> Self {
        self.outbound_proxy_url = Some(Some(outbound_proxy_url.into()));
        self
    }

    /// Sends `outbound_proxy_url` as `null`, clearing it.
    #[must_use]
    pub fn clear_outbound_proxy_url(mut self) -> Self {
        self.outbound_proxy_url = Some(None);
        self
    }
}

impl crate::models::codec::Decode for CreateRegistryProxyRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("credentials_secret")?;
        let field_1 = fields.nullable("egress")?;
        let field_2 = fields.nullable("mirror")?;
        let field_3 = fields.required("name")?;
        let field_4 = fields.nullable("outbound_no_proxy")?;
        let field_5 = fields.nullable("outbound_proxy_url")?;
        let field_6 = fields.required("remote_url")?;
        let rest = fields.rest()?;
        Ok(Self {
            credentials_secret: field_0,
            egress: field_1,
            mirror: field_2,
            name: field_3,
            outbound_no_proxy: field_4,
            outbound_proxy_url: field_5,
            remote_url: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateRegistryProxyRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "credentials_secret", &self.credentials_secret)?;
        crate::models::codec::put_some(out, "egress", &self.egress)?;
        crate::models::codec::put_some(out, "mirror", &self.mirror)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "outbound_no_proxy", &self.outbound_no_proxy)?;
        crate::models::codec::put_some(out, "outbound_proxy_url", &self.outbound_proxy_url)?;
        out.put("remote_url", &self.remote_url)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateRegistryProxyRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateRegistryProxyRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
