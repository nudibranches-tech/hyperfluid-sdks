// this file is @generated
use super::user_pool_client_kind::UserPoolClientKind;

#[derive(Clone, Debug, PartialEq)]
pub struct CreateUserPoolClientRequest {
    pub kind: UserPoolClientKind,

    pub name: String,

    pub native: Option<Option<bool>>,

    pub post_logout_redirect_uris: Option<Vec<String>>,

    pub redirect_uris: Option<Vec<String>>,

    pub scopes: Option<Vec<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateUserPoolClientRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(kind: impl Into<UserPoolClientKind>, name: impl Into<String>) -> Self {
        Self {
            kind: kind.into(),
            name: name.into(),
            native: None,
            post_logout_redirect_uris: None,
            redirect_uris: None,
            scopes: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `native`.
    #[must_use]
    pub fn native(mut self, native: impl Into<bool>) -> Self {
        self.native = Some(Some(native.into()));
        self
    }

    /// Sends `native` as `null`, clearing it.
    #[must_use]
    pub fn clear_native(mut self) -> Self {
        self.native = Some(None);
        self
    }

    /// Sets `post_logout_redirect_uris`.
    #[must_use]
    pub fn post_logout_redirect_uris(
        mut self,
        post_logout_redirect_uris: impl Into<Vec<String>>,
    ) -> Self {
        self.post_logout_redirect_uris = Some(post_logout_redirect_uris.into());
        self
    }

    /// Sets `redirect_uris`.
    #[must_use]
    pub fn redirect_uris(mut self, redirect_uris: impl Into<Vec<String>>) -> Self {
        self.redirect_uris = Some(redirect_uris.into());
        self
    }

    /// Sets `scopes`.
    #[must_use]
    pub fn scopes(mut self, scopes: impl Into<Vec<String>>) -> Self {
        self.scopes = Some(scopes.into());
        self
    }
}

impl crate::models::codec::Decode for CreateUserPoolClientRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("kind")?;
        let field_1 = fields.required("name")?;
        let field_2 = fields.nullable("native")?;
        let field_3 = fields.optional("post_logout_redirect_uris")?;
        let field_4 = fields.optional("redirect_uris")?;
        let field_5 = fields.optional("scopes")?;
        let rest = fields.rest()?;
        Ok(Self {
            kind: field_0,
            name: field_1,
            native: field_2,
            post_logout_redirect_uris: field_3,
            redirect_uris: field_4,
            scopes: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateUserPoolClientRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("kind", &self.kind)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "native", &self.native)?;
        crate::models::codec::put_some(
            out,
            "post_logout_redirect_uris",
            &self.post_logout_redirect_uris,
        )?;
        crate::models::codec::put_some(out, "redirect_uris", &self.redirect_uris)?;
        crate::models::codec::put_some(out, "scopes", &self.scopes)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateUserPoolClientRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateUserPoolClientRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
