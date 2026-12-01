// this file is @generated

#[derive(Clone, Debug, Default, PartialEq)]
pub struct CodePullRequestRequest {
    pub body: Option<Option<String>>,

    /// Open it as a draft (GitHub draft; `Draft:` title on GitLab, `WIP:` on
    /// Forgejo).
    pub draft: Option<Option<bool>>,

    /// The repository name; absent = the primary (first) one.
    pub repository: Option<Option<String>>,

    /// Defaults to the session title. Also the message of the commit that
    /// takes the uncommitted work.
    pub title: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CodePullRequestRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            body: None,
            draft: None,
            repository: None,
            title: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `body`.
    #[must_use]
    pub fn body(mut self, body: impl Into<String>) -> Self {
        self.body = Some(Some(body.into()));
        self
    }

    /// Sends `body` as `null`, clearing it.
    #[must_use]
    pub fn clear_body(mut self) -> Self {
        self.body = Some(None);
        self
    }

    /// Sets `draft`.
    #[must_use]
    pub fn draft(mut self, draft: impl Into<bool>) -> Self {
        self.draft = Some(Some(draft.into()));
        self
    }

    /// Sends `draft` as `null`, clearing it.
    #[must_use]
    pub fn clear_draft(mut self) -> Self {
        self.draft = Some(None);
        self
    }

    /// Sets `repository`.
    #[must_use]
    pub fn repository(mut self, repository: impl Into<String>) -> Self {
        self.repository = Some(Some(repository.into()));
        self
    }

    /// Sends `repository` as `null`, clearing it.
    #[must_use]
    pub fn clear_repository(mut self) -> Self {
        self.repository = Some(None);
        self
    }

    /// Sets `title`.
    #[must_use]
    pub fn title(mut self, title: impl Into<String>) -> Self {
        self.title = Some(Some(title.into()));
        self
    }

    /// Sends `title` as `null`, clearing it.
    #[must_use]
    pub fn clear_title(mut self) -> Self {
        self.title = Some(None);
        self
    }
}

impl crate::models::codec::Decode for CodePullRequestRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("body")?;
        let field_1 = fields.nullable("draft")?;
        let field_2 = fields.nullable("repository")?;
        let field_3 = fields.nullable("title")?;
        let rest = fields.rest()?;
        Ok(Self {
            body: field_0,
            draft: field_1,
            repository: field_2,
            title: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CodePullRequestRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "body", &self.body)?;
        crate::models::codec::put_some(out, "draft", &self.draft)?;
        crate::models::codec::put_some(out, "repository", &self.repository)?;
        crate::models::codec::put_some(out, "title", &self.title)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CodePullRequestRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CodePullRequestRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
