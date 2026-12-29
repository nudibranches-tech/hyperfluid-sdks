// this file is @generated
use super::identity_login_endpoint_kind::IdentityLoginEndpointKind;

/// One address of the database's primary. Poolers are never listed: they
/// cannot carry this sign-in.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct IdentityLoginEndpoint {
    pub host: String,

    pub kind: IdentityLoginEndpointKind,

    pub port: i32,

    /// The name the server's certificate carries: what `sslmode=verify-full`
    /// must check whatever address is dialled.
    pub tls_server_name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl IdentityLoginEndpoint {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        host: impl Into<String>,
        kind: impl Into<IdentityLoginEndpointKind>,
        port: i32,
        tls_server_name: impl Into<String>,
    ) -> Self {
        Self {
            host: host.into(),
            kind: kind.into(),
            port,
            tls_server_name: tls_server_name.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for IdentityLoginEndpoint {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("host")?;
        let field_1 = fields.required("kind")?;
        let field_2 = fields.required("port")?;
        let field_3 = fields.required("tls_server_name")?;
        let rest = fields.rest()?;
        Ok(Self {
            host: field_0,
            kind: field_1,
            port: field_2,
            tls_server_name: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for IdentityLoginEndpoint {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("host", &self.host)?;
        out.put("kind", &self.kind)?;
        out.put("port", &self.port)?;
        out.put("tls_server_name", &self.tls_server_name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for IdentityLoginEndpoint {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for IdentityLoginEndpoint {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
