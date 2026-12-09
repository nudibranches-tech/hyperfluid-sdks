// this file is @generated

/// One commit, with who wrote it and for whom.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CodeCommit {
    /// Lines it added and removed; `None` when the forge does not count them.
    pub additions: Option<i32>,

    pub author_email: String,

    /// Empty when the forge does not say.
    pub author_name: String,

    pub authored_at: Option<chrono::DateTime<chrono::Utc>>,

    /// The console wrote it for the person who is its author (a Spec edit, a merge of `main`).
    pub console_write: bool,

    pub deletions: Option<i32>,

    pub message: String,

    /// The person a Builder run wrote it for, from its `On-Behalf-Of` trailer.
    pub on_behalf_of: Option<String>,

    /// The Builder run that wrote it, from its `Yggdrasil-Run` trailer.
    pub run_id: Option<uuid::Uuid>,

    pub sha: String,

    /// The first line of the message.
    pub subject: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CodeCommit {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        author_email: impl Into<String>,
        author_name: impl Into<String>,
        console_write: bool,
        message: impl Into<String>,
        sha: impl Into<String>,
        subject: impl Into<String>,
    ) -> Self {
        Self {
            additions: None,
            author_email: author_email.into(),
            author_name: author_name.into(),
            authored_at: None,
            console_write,
            deletions: None,
            message: message.into(),
            on_behalf_of: None,
            run_id: None,
            sha: sha.into(),
            subject: subject.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CodeCommit {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("additions")?;
        let field_1 = fields.required("author_email")?;
        let field_2 = fields.required("author_name")?;
        let field_3 = fields.optional("authored_at")?;
        let field_4 = fields.required("console_write")?;
        let field_5 = fields.optional("deletions")?;
        let field_6 = fields.required("message")?;
        let field_7 = fields.optional("on_behalf_of")?;
        let field_8 = fields.optional("run_id")?;
        let field_9 = fields.required("sha")?;
        let field_10 = fields.required("subject")?;
        let rest = fields.rest()?;
        Ok(Self {
            additions: field_0,
            author_email: field_1,
            author_name: field_2,
            authored_at: field_3,
            console_write: field_4,
            deletions: field_5,
            message: field_6,
            on_behalf_of: field_7,
            run_id: field_8,
            sha: field_9,
            subject: field_10,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CodeCommit {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "additions", &self.additions)?;
        out.put("author_email", &self.author_email)?;
        out.put("author_name", &self.author_name)?;
        crate::models::codec::put_some(out, "authored_at", &self.authored_at)?;
        out.put("console_write", &self.console_write)?;
        crate::models::codec::put_some(out, "deletions", &self.deletions)?;
        out.put("message", &self.message)?;
        crate::models::codec::put_some(out, "on_behalf_of", &self.on_behalf_of)?;
        crate::models::codec::put_some(out, "run_id", &self.run_id)?;
        out.put("sha", &self.sha)?;
        out.put("subject", &self.subject)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CodeCommit {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CodeCommit {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
