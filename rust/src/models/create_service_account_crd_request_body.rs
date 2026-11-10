// this file is @generated

/// The Keycloak client settings that can be chosen up front.
///
/// All of them are optional and fall back to the confidential-machine-account
/// defaults this endpoint has always applied, so a caller that only sends
/// `client_id` gets exactly the account it used to get.
///
/// `public_client` is worth setting here rather than editing afterwards:
/// switching a confidential client to public later destroys its stored secret
/// and there is no way to recover the old one.
#[derive(Clone, Debug, PartialEq)]
pub struct CreateServiceAccountCrdRequestBody {
    /// The Keycloak client id, also the name of the `ServiceAccount` resource:
    /// lowercase letters, digits and hyphens. Clients usually derive it from
    /// `display_name` as a slug.
    pub client_id: String,

    pub description: Option<Option<String>>,

    /// Human-readable name shown in the console; any characters. Defaults to
    /// `client_id`.
    pub display_name: Option<Option<String>>,

    pub enabled: Option<Option<bool>>,

    pub public_client: Option<Option<bool>>,

    pub redirect_uris: Option<Option<Vec<String>>>,

    pub web_origins: Option<Option<Vec<String>>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateServiceAccountCrdRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(client_id: impl Into<String>) -> Self {
        Self {
            client_id: client_id.into(),
            description: None,
            display_name: None,
            enabled: None,
            public_client: None,
            redirect_uris: None,
            web_origins: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `description`.
    #[must_use]
    pub fn description(mut self, description: impl Into<String>) -> Self {
        self.description = Some(Some(description.into()));
        self
    }

    /// Sends `description` as `null`, clearing it.
    #[must_use]
    pub fn clear_description(mut self) -> Self {
        self.description = Some(None);
        self
    }

    /// Sets `display_name`.
    #[must_use]
    pub fn display_name(mut self, display_name: impl Into<String>) -> Self {
        self.display_name = Some(Some(display_name.into()));
        self
    }

    /// Sends `display_name` as `null`, clearing it.
    #[must_use]
    pub fn clear_display_name(mut self) -> Self {
        self.display_name = Some(None);
        self
    }

    /// Sets `enabled`.
    #[must_use]
    pub fn enabled(mut self, enabled: impl Into<bool>) -> Self {
        self.enabled = Some(Some(enabled.into()));
        self
    }

    /// Sends `enabled` as `null`, clearing it.
    #[must_use]
    pub fn clear_enabled(mut self) -> Self {
        self.enabled = Some(None);
        self
    }

    /// Sets `public_client`.
    #[must_use]
    pub fn public_client(mut self, public_client: impl Into<bool>) -> Self {
        self.public_client = Some(Some(public_client.into()));
        self
    }

    /// Sends `public_client` as `null`, clearing it.
    #[must_use]
    pub fn clear_public_client(mut self) -> Self {
        self.public_client = Some(None);
        self
    }

    /// Sets `redirect_uris`.
    #[must_use]
    pub fn redirect_uris(mut self, redirect_uris: impl Into<Vec<String>>) -> Self {
        self.redirect_uris = Some(Some(redirect_uris.into()));
        self
    }

    /// Sends `redirect_uris` as `null`, clearing it.
    #[must_use]
    pub fn clear_redirect_uris(mut self) -> Self {
        self.redirect_uris = Some(None);
        self
    }

    /// Sets `web_origins`.
    #[must_use]
    pub fn web_origins(mut self, web_origins: impl Into<Vec<String>>) -> Self {
        self.web_origins = Some(Some(web_origins.into()));
        self
    }

    /// Sends `web_origins` as `null`, clearing it.
    #[must_use]
    pub fn clear_web_origins(mut self) -> Self {
        self.web_origins = Some(None);
        self
    }
}

impl crate::models::codec::Decode for CreateServiceAccountCrdRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("client_id")?;
        let field_1 = fields.nullable("description")?;
        let field_2 = fields.nullable("display_name")?;
        let field_3 = fields.nullable("enabled")?;
        let field_4 = fields.nullable("public_client")?;
        let field_5 = fields.nullable("redirect_uris")?;
        let field_6 = fields.nullable("web_origins")?;
        let rest = fields.rest()?;
        Ok(Self {
            client_id: field_0,
            description: field_1,
            display_name: field_2,
            enabled: field_3,
            public_client: field_4,
            redirect_uris: field_5,
            web_origins: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateServiceAccountCrdRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("client_id", &self.client_id)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        crate::models::codec::put_some(out, "display_name", &self.display_name)?;
        crate::models::codec::put_some(out, "enabled", &self.enabled)?;
        crate::models::codec::put_some(out, "public_client", &self.public_client)?;
        crate::models::codec::put_some(out, "redirect_uris", &self.redirect_uris)?;
        crate::models::codec::put_some(out, "web_origins", &self.web_origins)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateServiceAccountCrdRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateServiceAccountCrdRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
