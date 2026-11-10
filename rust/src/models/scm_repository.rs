// this file is @generated

/// A repository the user can pick to clone into a dev-workstation.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ScmRepository {
    /// HTTPS clone URL, ready to use as the workstation's `repo_url`. Built
    /// server-side from an origin the console validated — github.com for a
    /// GitHub credential, the credential's own instance for GitLab — because a
    /// self-managed GitLab is only knowable from the credential, and because
    /// this string decides what a workstation fetches and offers its token to.
    pub clone_url: String,

    /// Default branch — pre-fills the branch picker as a sensible starting point.
    pub default_branch: String,

    /// Short description for the picker subtitle, if the SCM has one.
    pub description: Option<String>,

    /// Canonical path identifier: `owner/name` on GitHub, and the full
    /// `group/subgroup/project` path on GitLab, where namespaces nest. Pass it
    /// back verbatim as the `repo` parameter of the branches endpoint.
    pub full_name: String,

    /// Browsable URL on the forge the credential points at, behind the picker's
    /// open-in-a-new-tab link.
    pub html_url: String,

    pub private: bool,

    /// ISO-8601 timestamp of the last push, used to sort and label the picker
    /// rows ("Updated 3 days ago").
    pub updated_at: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ScmRepository {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        clone_url: impl Into<String>,
        default_branch: impl Into<String>,
        full_name: impl Into<String>,
        html_url: impl Into<String>,
        private: bool,
        updated_at: impl Into<String>,
    ) -> Self {
        Self {
            clone_url: clone_url.into(),
            default_branch: default_branch.into(),
            description: None,
            full_name: full_name.into(),
            html_url: html_url.into(),
            private,
            updated_at: updated_at.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ScmRepository {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("clone_url")?;
        let field_1 = fields.required("default_branch")?;
        let field_2 = fields.optional("description")?;
        let field_3 = fields.required("full_name")?;
        let field_4 = fields.required("html_url")?;
        let field_5 = fields.required("private")?;
        let field_6 = fields.required("updated_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            clone_url: field_0,
            default_branch: field_1,
            description: field_2,
            full_name: field_3,
            html_url: field_4,
            private: field_5,
            updated_at: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ScmRepository {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("clone_url", &self.clone_url)?;
        out.put("default_branch", &self.default_branch)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        out.put("full_name", &self.full_name)?;
        out.put("html_url", &self.html_url)?;
        out.put("private", &self.private)?;
        out.put("updated_at", &self.updated_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ScmRepository {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ScmRepository {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
