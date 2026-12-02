// this file is @generated

/// The connection to save. `token` and `ca_pem` are write-only: the API never
/// returns them. A token is required when the address, root path or CA
/// changes: the stored one only goes to the Argo CD it was saved for.
#[derive(Clone, Debug, PartialEq)]
pub struct PutArgocdConnectionRequest {
    /// PEM certificates added to the roots the console trusts for this Argo CD
    /// (at most 16 KiB). Omitted: the stored CA is kept while the address is
    /// unchanged; an empty string removes it.
    pub ca_pem: Option<Option<String>>,

    /// The cluster the applications deploy to, as Argo CD names it (a server
    /// URL or a cluster name). Unset: Argo CD's own cluster, `in-cluster`.
    pub destination_server: Option<Option<String>>,

    /// The AppProject the token is scoped to.
    pub project: String,

    /// The project role token. Omitted: the stored token is kept.
    pub token: Option<Option<String>>,

    /// `https://host[:port][/rootpath]`, a DNS name.
    pub url: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PutArgocdConnectionRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(project: impl Into<String>, url: impl Into<String>) -> Self {
        Self {
            ca_pem: None,
            destination_server: None,
            project: project.into(),
            token: None,
            url: url.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `ca_pem`.
    #[must_use]
    pub fn ca_pem(mut self, ca_pem: impl Into<String>) -> Self {
        self.ca_pem = Some(Some(ca_pem.into()));
        self
    }

    /// Sends `ca_pem` as `null`, clearing it.
    #[must_use]
    pub fn clear_ca_pem(mut self) -> Self {
        self.ca_pem = Some(None);
        self
    }

    /// Sets `destination_server`.
    #[must_use]
    pub fn destination_server(mut self, destination_server: impl Into<String>) -> Self {
        self.destination_server = Some(Some(destination_server.into()));
        self
    }

    /// Sends `destination_server` as `null`, clearing it.
    #[must_use]
    pub fn clear_destination_server(mut self) -> Self {
        self.destination_server = Some(None);
        self
    }

    /// Sets `token`.
    #[must_use]
    pub fn token(mut self, token: impl Into<String>) -> Self {
        self.token = Some(Some(token.into()));
        self
    }

    /// Sends `token` as `null`, clearing it.
    #[must_use]
    pub fn clear_token(mut self) -> Self {
        self.token = Some(None);
        self
    }
}

impl crate::models::codec::Decode for PutArgocdConnectionRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("ca_pem")?;
        let field_1 = fields.nullable("destination_server")?;
        let field_2 = fields.required("project")?;
        let field_3 = fields.nullable("token")?;
        let field_4 = fields.required("url")?;
        let rest = fields.rest()?;
        Ok(Self {
            ca_pem: field_0,
            destination_server: field_1,
            project: field_2,
            token: field_3,
            url: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PutArgocdConnectionRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "ca_pem", &self.ca_pem)?;
        crate::models::codec::put_some(out, "destination_server", &self.destination_server)?;
        out.put("project", &self.project)?;
        crate::models::codec::put_some(out, "token", &self.token)?;
        out.put("url", &self.url)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PutArgocdConnectionRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PutArgocdConnectionRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
