// this file is @generated

/// Editable Keycloak-client settings. `client_id` is not among them — the CRD
/// marks it immutable, since changing it would re-point the account's grants.
#[derive(Clone, Debug, PartialEq)]
pub struct UpdateServiceAccountCrdRequestBody {
    pub description: Option<Option<String>>,

    pub enabled: bool,

    /// `true` switches the client to browser flow: it authenticates without a
    /// secret, and its stored credentials are dropped.
    pub public_client: bool,

    pub redirect_uris: Vec<String>,

    pub web_origins: Vec<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateServiceAccountCrdRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        enabled: bool,
        public_client: bool,
        redirect_uris: Vec<String>,
        web_origins: Vec<String>,
    ) -> Self {
        Self {
            description: None,
            enabled,
            public_client,
            redirect_uris,
            web_origins,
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
}

impl crate::models::codec::Decode for UpdateServiceAccountCrdRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("description")?;
        let field_1 = fields.required("enabled")?;
        let field_2 = fields.required("public_client")?;
        let field_3 = fields.required("redirect_uris")?;
        let field_4 = fields.required("web_origins")?;
        let rest = fields.rest()?;
        Ok(Self {
            description: field_0,
            enabled: field_1,
            public_client: field_2,
            redirect_uris: field_3,
            web_origins: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdateServiceAccountCrdRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "description", &self.description)?;
        out.put("enabled", &self.enabled)?;
        out.put("public_client", &self.public_client)?;
        out.put("redirect_uris", &self.redirect_uris)?;
        out.put("web_origins", &self.web_origins)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpdateServiceAccountCrdRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdateServiceAccountCrdRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
