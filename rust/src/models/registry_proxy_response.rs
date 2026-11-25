// this file is @generated
use super::mirror_state_response::MirrorStateResponse;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RegistryProxyResponse {
    pub credentials_secret: Option<String>,

    /// Why the proxy is not ready, or the last reconcile message.
    pub message: Option<String>,

    pub mirror: Option<MirrorStateResponse>,

    /// The upstream slug, the key of every proxy route.
    pub name: String,

    pub outbound_proxy_url: Option<String>,

    /// The reference prefix clients pull through, once reconciled:
    /// `<org>.rg.<base>/<harbor>/proxy-<name>/`.
    pub pull_prefix: Option<String>,

    pub ready: bool,

    /// Host the upstream's images are named with (`docker.io`), once reconciled.
    pub reference_host: Option<String>,

    pub remote_url: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RegistryProxyResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>, ready: bool, remote_url: impl Into<String>) -> Self {
        Self {
            credentials_secret: None,
            message: None,
            mirror: None,
            name: name.into(),
            outbound_proxy_url: None,
            pull_prefix: None,
            ready,
            reference_host: None,
            remote_url: remote_url.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RegistryProxyResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("credentials_secret")?;
        let field_1 = fields.optional("message")?;
        let field_2 = fields.optional("mirror")?;
        let field_3 = fields.required("name")?;
        let field_4 = fields.optional("outbound_proxy_url")?;
        let field_5 = fields.optional("pull_prefix")?;
        let field_6 = fields.required("ready")?;
        let field_7 = fields.optional("reference_host")?;
        let field_8 = fields.required("remote_url")?;
        let rest = fields.rest()?;
        Ok(Self {
            credentials_secret: field_0,
            message: field_1,
            mirror: field_2,
            name: field_3,
            outbound_proxy_url: field_4,
            pull_prefix: field_5,
            ready: field_6,
            reference_host: field_7,
            remote_url: field_8,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RegistryProxyResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "credentials_secret", &self.credentials_secret)?;
        crate::models::codec::put_some(out, "message", &self.message)?;
        crate::models::codec::put_some(out, "mirror", &self.mirror)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "outbound_proxy_url", &self.outbound_proxy_url)?;
        crate::models::codec::put_some(out, "pull_prefix", &self.pull_prefix)?;
        out.put("ready", &self.ready)?;
        crate::models::codec::put_some(out, "reference_host", &self.reference_host)?;
        out.put("remote_url", &self.remote_url)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RegistryProxyResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RegistryProxyResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
