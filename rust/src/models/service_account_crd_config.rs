// this file is @generated

/// Keycloak-client settings read back from the `ServiceAccount` CRD, for the
/// console's configuration screen. These live only on the CRD — the console
/// database row carries identity and credentials, not client settings.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ServiceAccountCrdConfig {
    pub client_id: String,

    pub description: Option<String>,

    pub direct_access_grants_enabled: bool,

    pub enabled: bool,

    /// `true` means a browser-flow (public) client that authenticates without a
    /// secret. Such an account has no downloadable credentials.
    pub public_client: bool,

    /// `true` once the operator has reconciled the spec into Keycloak.
    pub ready: bool,

    pub redirect_uris: Vec<String>,

    /// Set while a requested secret rotation has not been applied yet.
    pub secret_rotation_pending: bool,

    pub service_accounts_enabled: bool,

    pub web_origins: Vec<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ServiceAccountCrdConfig {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        client_id: impl Into<String>,
        direct_access_grants_enabled: bool,
        enabled: bool,
        public_client: bool,
        ready: bool,
        redirect_uris: Vec<String>,
        secret_rotation_pending: bool,
        service_accounts_enabled: bool,
        web_origins: Vec<String>,
    ) -> Self {
        Self {
            client_id: client_id.into(),
            description: None,
            direct_access_grants_enabled,
            enabled,
            public_client,
            ready,
            redirect_uris,
            secret_rotation_pending,
            service_accounts_enabled,
            web_origins,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ServiceAccountCrdConfig {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("client_id")?;
        let field_1 = fields.optional("description")?;
        let field_2 = fields.required("direct_access_grants_enabled")?;
        let field_3 = fields.required("enabled")?;
        let field_4 = fields.required("public_client")?;
        let field_5 = fields.required("ready")?;
        let field_6 = fields.required("redirect_uris")?;
        let field_7 = fields.required("secret_rotation_pending")?;
        let field_8 = fields.required("service_accounts_enabled")?;
        let field_9 = fields.required("web_origins")?;
        let rest = fields.rest()?;
        Ok(Self {
            client_id: field_0,
            description: field_1,
            direct_access_grants_enabled: field_2,
            enabled: field_3,
            public_client: field_4,
            ready: field_5,
            redirect_uris: field_6,
            secret_rotation_pending: field_7,
            service_accounts_enabled: field_8,
            web_origins: field_9,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ServiceAccountCrdConfig {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("client_id", &self.client_id)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        out.put(
            "direct_access_grants_enabled",
            &self.direct_access_grants_enabled,
        )?;
        out.put("enabled", &self.enabled)?;
        out.put("public_client", &self.public_client)?;
        out.put("ready", &self.ready)?;
        out.put("redirect_uris", &self.redirect_uris)?;
        out.put("secret_rotation_pending", &self.secret_rotation_pending)?;
        out.put("service_accounts_enabled", &self.service_accounts_enabled)?;
        out.put("web_origins", &self.web_origins)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ServiceAccountCrdConfig {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ServiceAccountCrdConfig {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
