// this file is @generated

/// A user created by invitation: they get an email to verify their address
/// and set a password.
#[derive(Clone, Debug, PartialEq)]
pub struct UserInvite {
    /// Client of the pool the email's "back to application" link returns to.
    /// Goes with `redirect_uri`: both or neither.
    pub client_id: Option<Option<String>>,

    pub email: String,

    pub first_name: Option<Option<String>>,

    pub last_name: Option<Option<String>>,

    /// One of the redirect URIs registered on `client_id`, matched exactly.
    pub redirect_uri: Option<Option<String>>,

    /// Email the invitation now. With `false` the account is only created and
    /// the invitation can be sent later with `POST /users/{user_id}/invitation`.
    pub send_invitation: Option<bool>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UserInvite {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(email: impl Into<String>) -> Self {
        Self {
            client_id: None,
            email: email.into(),
            first_name: None,
            last_name: None,
            redirect_uri: None,
            send_invitation: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `client_id`.
    #[must_use]
    pub fn client_id(mut self, client_id: impl Into<String>) -> Self {
        self.client_id = Some(Some(client_id.into()));
        self
    }

    /// Sends `client_id` as `null`, clearing it.
    #[must_use]
    pub fn clear_client_id(mut self) -> Self {
        self.client_id = Some(None);
        self
    }

    /// Sets `first_name`.
    #[must_use]
    pub fn first_name(mut self, first_name: impl Into<String>) -> Self {
        self.first_name = Some(Some(first_name.into()));
        self
    }

    /// Sends `first_name` as `null`, clearing it.
    #[must_use]
    pub fn clear_first_name(mut self) -> Self {
        self.first_name = Some(None);
        self
    }

    /// Sets `last_name`.
    #[must_use]
    pub fn last_name(mut self, last_name: impl Into<String>) -> Self {
        self.last_name = Some(Some(last_name.into()));
        self
    }

    /// Sends `last_name` as `null`, clearing it.
    #[must_use]
    pub fn clear_last_name(mut self) -> Self {
        self.last_name = Some(None);
        self
    }

    /// Sets `redirect_uri`.
    #[must_use]
    pub fn redirect_uri(mut self, redirect_uri: impl Into<String>) -> Self {
        self.redirect_uri = Some(Some(redirect_uri.into()));
        self
    }

    /// Sends `redirect_uri` as `null`, clearing it.
    #[must_use]
    pub fn clear_redirect_uri(mut self) -> Self {
        self.redirect_uri = Some(None);
        self
    }

    /// Sets `send_invitation`.
    #[must_use]
    pub fn send_invitation(mut self, send_invitation: impl Into<bool>) -> Self {
        self.send_invitation = Some(send_invitation.into());
        self
    }
}

impl crate::models::codec::Decode for UserInvite {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("client_id")?;
        let field_1 = fields.required("email")?;
        let field_2 = fields.nullable("first_name")?;
        let field_3 = fields.nullable("last_name")?;
        let field_4 = fields.nullable("redirect_uri")?;
        let field_5 = fields.optional("send_invitation")?;
        let rest = fields.rest()?;
        Ok(Self {
            client_id: field_0,
            email: field_1,
            first_name: field_2,
            last_name: field_3,
            redirect_uri: field_4,
            send_invitation: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UserInvite {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "client_id", &self.client_id)?;
        out.put("email", &self.email)?;
        crate::models::codec::put_some(out, "first_name", &self.first_name)?;
        crate::models::codec::put_some(out, "last_name", &self.last_name)?;
        crate::models::codec::put_some(out, "redirect_uri", &self.redirect_uri)?;
        crate::models::codec::put_some(out, "send_invitation", &self.send_invitation)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UserInvite {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UserInvite {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
