// this file is @generated

/// The client's redirect addresses: what can change without a new client ID.
#[derive(Clone, Debug, PartialEq)]
pub struct UpdateUserPoolClientRequest {
    pub post_logout_redirect_uris: Option<Vec<String>>,

    pub redirect_uris: Vec<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateUserPoolClientRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(redirect_uris: Vec<String>) -> Self {
        Self {
            post_logout_redirect_uris: None,
            redirect_uris,
            extra: serde_json::Map::new(),
        }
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
}

impl crate::models::codec::Decode for UpdateUserPoolClientRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("post_logout_redirect_uris")?;
        let field_1 = fields.required("redirect_uris")?;
        let rest = fields.rest()?;
        Ok(Self {
            post_logout_redirect_uris: field_0,
            redirect_uris: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdateUserPoolClientRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(
            out,
            "post_logout_redirect_uris",
            &self.post_logout_redirect_uris,
        )?;
        out.put("redirect_uris", &self.redirect_uris)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpdateUserPoolClientRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdateUserPoolClientRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
