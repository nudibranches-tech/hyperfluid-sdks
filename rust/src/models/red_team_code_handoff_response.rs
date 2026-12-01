// this file is @generated

/// The preview of a finding's hand-off to a new Code session: what the member
/// reads before starting it with `POST …/code/sessions` and
/// `handoff: {run_id, finding_id}`, which resolves the same fields server
/// side into a `security_review` session. Its prompt reaches the agent only if
/// the agent asks before every write-class tool call.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RedTeamCodeHandoffResponse {
    pub finding_id: uuid::Uuid,

    /// Markdown, the audit's strings fenced as in the workstation hand-off.
    pub prompt: String,

    /// `github`, `gitlab` or `forgejo`.
    pub repository_provider: String,

    pub repository_url: String,

    pub run_id: uuid::Uuid,

    /// The repository's organization credential, when it has one.
    pub scm_secret_id: Option<uuid::Uuid>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RedTeamCodeHandoffResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        finding_id: uuid::Uuid,
        prompt: impl Into<String>,
        repository_provider: impl Into<String>,
        repository_url: impl Into<String>,
        run_id: uuid::Uuid,
    ) -> Self {
        Self {
            finding_id,
            prompt: prompt.into(),
            repository_provider: repository_provider.into(),
            repository_url: repository_url.into(),
            run_id,
            scm_secret_id: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RedTeamCodeHandoffResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("finding_id")?;
        let field_1 = fields.required("prompt")?;
        let field_2 = fields.required("repository_provider")?;
        let field_3 = fields.required("repository_url")?;
        let field_4 = fields.required("run_id")?;
        let field_5 = fields.optional("scm_secret_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            finding_id: field_0,
            prompt: field_1,
            repository_provider: field_2,
            repository_url: field_3,
            run_id: field_4,
            scm_secret_id: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RedTeamCodeHandoffResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("finding_id", &self.finding_id)?;
        out.put("prompt", &self.prompt)?;
        out.put("repository_provider", &self.repository_provider)?;
        out.put("repository_url", &self.repository_url)?;
        out.put("run_id", &self.run_id)?;
        crate::models::codec::put_some(out, "scm_secret_id", &self.scm_secret_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RedTeamCodeHandoffResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RedTeamCodeHandoffResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
