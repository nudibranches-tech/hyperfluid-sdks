// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CodePullRequestResponse {
    /// The working branch that was pushed.
    pub branch: String,

    pub number: Option<i64>,

    pub repository: String,

    pub url: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CodePullRequestResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        branch: impl Into<String>,
        repository: impl Into<String>,
        url: impl Into<String>,
    ) -> Self {
        Self {
            branch: branch.into(),
            number: None,
            repository: repository.into(),
            url: url.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CodePullRequestResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("branch")?;
        let field_1 = fields.optional("number")?;
        let field_2 = fields.required("repository")?;
        let field_3 = fields.required("url")?;
        let rest = fields.rest()?;
        Ok(Self {
            branch: field_0,
            number: field_1,
            repository: field_2,
            url: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CodePullRequestResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("branch", &self.branch)?;
        crate::models::codec::put_some(out, "number", &self.number)?;
        out.put("repository", &self.repository)?;
        out.put("url", &self.url)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CodePullRequestResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CodePullRequestResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
