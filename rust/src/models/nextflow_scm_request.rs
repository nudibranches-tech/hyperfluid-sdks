// this file is @generated
use super::nextflow_scm_platform::NextflowScmPlatform;

/// Private Git provider the head pulls pipelines from (ADR-0050 §7).
#[derive(Clone, Debug, PartialEq)]
pub struct NextflowScmRequest {
    pub platform: NextflowScmPlatform,

    /// Base URL of a self-hosted server. `None` means the platform's public
    /// service.
    pub server: Option<String>,

    /// Name of a plaintext secret-manager entry holding the access token.
    pub token_secret: String,

    pub user: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl NextflowScmRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(platform: impl Into<NextflowScmPlatform>, token_secret: impl Into<String>) -> Self {
        Self {
            platform: platform.into(),
            server: None,
            token_secret: token_secret.into(),
            user: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `server`.
    #[must_use]
    pub fn server(mut self, server: impl Into<String>) -> Self {
        self.server = Some(server.into());
        self
    }

    /// Sets `user`.
    #[must_use]
    pub fn user(mut self, user: impl Into<String>) -> Self {
        self.user = Some(user.into());
        self
    }
}

impl crate::models::codec::Decode for NextflowScmRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("platform")?;
        let field_1 = fields.optional("server")?;
        let field_2 = fields.required("token_secret")?;
        let field_3 = fields.optional("user")?;
        let rest = fields.rest()?;
        Ok(Self {
            platform: field_0,
            server: field_1,
            token_secret: field_2,
            user: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for NextflowScmRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("platform", &self.platform)?;
        crate::models::codec::put_some(out, "server", &self.server)?;
        out.put("token_secret", &self.token_secret)?;
        crate::models::codec::put_some(out, "user", &self.user)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for NextflowScmRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for NextflowScmRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
