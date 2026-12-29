// this file is @generated

/// The credentials of a client, shown once per secret version. Sent with
/// `Cache-Control: no-store`; never logged or audited.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct KafkaHfClientSecretResponse {
    pub audience: String,

    pub bootstrap_servers: Option<String>,

    pub client_secret: String,

    pub external_bootstrap_servers: Option<String>,

    pub keycloak_client_id: String,

    pub token_endpoint: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl KafkaHfClientSecretResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        audience: impl Into<String>,
        client_secret: impl Into<String>,
        keycloak_client_id: impl Into<String>,
        token_endpoint: impl Into<String>,
    ) -> Self {
        Self {
            audience: audience.into(),
            bootstrap_servers: None,
            client_secret: client_secret.into(),
            external_bootstrap_servers: None,
            keycloak_client_id: keycloak_client_id.into(),
            token_endpoint: token_endpoint.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for KafkaHfClientSecretResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("audience")?;
        let field_1 = fields.optional("bootstrap_servers")?;
        let field_2 = fields.required("client_secret")?;
        let field_3 = fields.optional("external_bootstrap_servers")?;
        let field_4 = fields.required("keycloak_client_id")?;
        let field_5 = fields.required("token_endpoint")?;
        let rest = fields.rest()?;
        Ok(Self {
            audience: field_0,
            bootstrap_servers: field_1,
            client_secret: field_2,
            external_bootstrap_servers: field_3,
            keycloak_client_id: field_4,
            token_endpoint: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for KafkaHfClientSecretResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("audience", &self.audience)?;
        crate::models::codec::put_some(out, "bootstrap_servers", &self.bootstrap_servers)?;
        out.put("client_secret", &self.client_secret)?;
        crate::models::codec::put_some(
            out,
            "external_bootstrap_servers",
            &self.external_bootstrap_servers,
        )?;
        out.put("keycloak_client_id", &self.keycloak_client_id)?;
        out.put("token_endpoint", &self.token_endpoint)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for KafkaHfClientSecretResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for KafkaHfClientSecretResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
