// this file is @generated

/// A connection to test. Empty: the stored connection. Otherwise the fields
/// given replace the stored ones; the stored token is used only when the
/// address, root path and CA are those it was saved for.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct TestArgocdConnectionRequest {
    pub ca_pem: Option<Option<String>>,

    pub destination_server: Option<Option<String>>,

    pub project: Option<Option<String>>,

    pub token: Option<Option<String>>,

    pub url: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TestArgocdConnectionRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            ca_pem: None,
            destination_server: None,
            project: None,
            token: None,
            url: None,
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

    /// Sets `project`.
    #[must_use]
    pub fn project(mut self, project: impl Into<String>) -> Self {
        self.project = Some(Some(project.into()));
        self
    }

    /// Sends `project` as `null`, clearing it.
    #[must_use]
    pub fn clear_project(mut self) -> Self {
        self.project = Some(None);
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

    /// Sets `url`.
    #[must_use]
    pub fn url(mut self, url: impl Into<String>) -> Self {
        self.url = Some(Some(url.into()));
        self
    }

    /// Sends `url` as `null`, clearing it.
    #[must_use]
    pub fn clear_url(mut self) -> Self {
        self.url = Some(None);
        self
    }
}

impl crate::models::codec::Decode for TestArgocdConnectionRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("ca_pem")?;
        let field_1 = fields.nullable("destination_server")?;
        let field_2 = fields.nullable("project")?;
        let field_3 = fields.nullable("token")?;
        let field_4 = fields.nullable("url")?;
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

impl crate::models::codec::Encode for TestArgocdConnectionRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "ca_pem", &self.ca_pem)?;
        crate::models::codec::put_some(out, "destination_server", &self.destination_server)?;
        crate::models::codec::put_some(out, "project", &self.project)?;
        crate::models::codec::put_some(out, "token", &self.token)?;
        crate::models::codec::put_some(out, "url", &self.url)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for TestArgocdConnectionRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for TestArgocdConnectionRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
