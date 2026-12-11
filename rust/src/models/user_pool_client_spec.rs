// this file is @generated
use super::user_pool_client_kind::UserPoolClientKind;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct UserPoolClientSpec {
    pub kind: UserPoolClientKind,

    /// `Public` only: a native app (RFC 8252 private-use schemes and loopback).
    pub native: Option<bool>,

    /// Name of a `UserPool` in the same namespace.
    pub pool_ref: String,

    pub post_logout_redirect_uris: Option<Vec<String>>,

    /// Exact redirect URIs.
    pub redirect_uris: Option<Vec<String>>,

    /// `Machine` only: `management:read` / `management:write` grant access to
    /// the pool's Management API.
    pub scopes: Option<Vec<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UserPoolClientSpec {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(kind: impl Into<UserPoolClientKind>, pool_ref: impl Into<String>) -> Self {
        Self {
            kind: kind.into(),
            native: None,
            pool_ref: pool_ref.into(),
            post_logout_redirect_uris: None,
            redirect_uris: None,
            scopes: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for UserPoolClientSpec {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("kind")?;
        let field_1 = fields.optional("native")?;
        let field_2 = fields.required("poolRef")?;
        let field_3 = fields.optional("postLogoutRedirectUris")?;
        let field_4 = fields.optional("redirectUris")?;
        let field_5 = fields.optional("scopes")?;
        let rest = fields.rest()?;
        Ok(Self {
            kind: field_0,
            native: field_1,
            pool_ref: field_2,
            post_logout_redirect_uris: field_3,
            redirect_uris: field_4,
            scopes: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UserPoolClientSpec {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("kind", &self.kind)?;
        crate::models::codec::put_some(out, "native", &self.native)?;
        out.put("poolRef", &self.pool_ref)?;
        crate::models::codec::put_some(
            out,
            "postLogoutRedirectUris",
            &self.post_logout_redirect_uris,
        )?;
        crate::models::codec::put_some(out, "redirectUris", &self.redirect_uris)?;
        crate::models::codec::put_some(out, "scopes", &self.scopes)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UserPoolClientSpec {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UserPoolClientSpec {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
