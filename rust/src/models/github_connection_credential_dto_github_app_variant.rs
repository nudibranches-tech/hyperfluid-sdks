// this file is @generated

/// GitHub App installation — org scope needs only
/// `Self-hosted runners: read & write` + `Metadata: read`.
#[derive(Clone, Debug, PartialEq)]
pub struct GithubConnectionCredentialDtoGithubAppVariant {
    /// App id (or client id) as shown on the App's settings page.
    pub app_id: String,

    /// **Optional.** The installation this connection is pinned to.
    ///
    /// Left out, Hyperfluid asks GitHub (`GET /app/installations`, signed
    /// with the key below) and fills it in — which is the whole point: the
    /// installation id is otherwise a number the user has to dig out of
    /// the tail of a `…/settings/installations/<id>` URL. It is only
    /// required when the App is installed on more than one account, and
    /// the 400 in that case names every candidate with its id.
    pub installation_id: Option<Option<String>>,

    pub kind: String,

    /// PEM-encoded App private key.
    pub private_key: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl GithubConnectionCredentialDtoGithubAppVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(app_id: impl Into<String>, private_key: impl Into<String>) -> Self {
        Self {
            app_id: app_id.into(),
            installation_id: None,
            kind: "github_app".into(),
            private_key: private_key.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `installation_id`.
    #[must_use]
    pub fn installation_id(mut self, installation_id: impl Into<String>) -> Self {
        self.installation_id = Some(Some(installation_id.into()));
        self
    }

    /// Sends `installation_id` as `null`, clearing it.
    #[must_use]
    pub fn clear_installation_id(mut self) -> Self {
        self.installation_id = Some(None);
        self
    }
}

impl crate::models::codec::Decode for GithubConnectionCredentialDtoGithubAppVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("app_id")?;
        let field_1 = fields.nullable("installation_id")?;
        let field_2 = fields.required("kind")?;
        let field_3 = fields.required("private_key")?;
        let rest = fields.rest()?;
        Ok(Self {
            app_id: field_0,
            installation_id: field_1,
            kind: field_2,
            private_key: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for GithubConnectionCredentialDtoGithubAppVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("app_id", &self.app_id)?;
        crate::models::codec::put_some(out, "installation_id", &self.installation_id)?;
        out.put("kind", &self.kind)?;
        out.put("private_key", &self.private_key)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for GithubConnectionCredentialDtoGithubAppVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for GithubConnectionCredentialDtoGithubAppVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
