// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct KafkaClientConnectionInfo {
    pub audience: String,

    /// The in-cluster listener (`security_protocol`, `sasl_mechanism`).
    pub bootstrap_servers: Option<String>,

    pub cluster_ca_available: bool,

    /// The gateway listener, when the cluster has external access (TLS: `SASL_SSL` with the
    /// cluster CA, same SASL mechanism).
    pub external_bootstrap_servers: Option<String>,

    /// Topics the client may use: a prefixed grant ends with `*`, full access is `*`.
    pub granted_topics: Vec<String>,

    pub sasl_mechanism: String,

    pub security_protocol: String,

    /// Absent while the client's credentials are not stored yet.
    pub token_endpoint: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl KafkaClientConnectionInfo {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        audience: impl Into<String>,
        cluster_ca_available: bool,
        granted_topics: Vec<String>,
        sasl_mechanism: impl Into<String>,
        security_protocol: impl Into<String>,
    ) -> Self {
        Self {
            audience: audience.into(),
            bootstrap_servers: None,
            cluster_ca_available,
            external_bootstrap_servers: None,
            granted_topics,
            sasl_mechanism: sasl_mechanism.into(),
            security_protocol: security_protocol.into(),
            token_endpoint: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for KafkaClientConnectionInfo {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("audience")?;
        let field_1 = fields.optional("bootstrap_servers")?;
        let field_2 = fields.required("cluster_ca_available")?;
        let field_3 = fields.optional("external_bootstrap_servers")?;
        let field_4 = fields.required("granted_topics")?;
        let field_5 = fields.required("sasl_mechanism")?;
        let field_6 = fields.required("security_protocol")?;
        let field_7 = fields.optional("token_endpoint")?;
        let rest = fields.rest()?;
        Ok(Self {
            audience: field_0,
            bootstrap_servers: field_1,
            cluster_ca_available: field_2,
            external_bootstrap_servers: field_3,
            granted_topics: field_4,
            sasl_mechanism: field_5,
            security_protocol: field_6,
            token_endpoint: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for KafkaClientConnectionInfo {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("audience", &self.audience)?;
        crate::models::codec::put_some(out, "bootstrap_servers", &self.bootstrap_servers)?;
        out.put("cluster_ca_available", &self.cluster_ca_available)?;
        crate::models::codec::put_some(
            out,
            "external_bootstrap_servers",
            &self.external_bootstrap_servers,
        )?;
        out.put("granted_topics", &self.granted_topics)?;
        out.put("sasl_mechanism", &self.sasl_mechanism)?;
        out.put("security_protocol", &self.security_protocol)?;
        crate::models::codec::put_some(out, "token_endpoint", &self.token_endpoint)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for KafkaClientConnectionInfo {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for KafkaClientConnectionInfo {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
