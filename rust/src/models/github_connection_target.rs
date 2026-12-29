// this file is @generated
use super::github_connection_target_kind::GithubConnectionTargetKind;

/// One place a stored `GithubConnection` can register a runner pool, as GitHub
/// itself reports it.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct GithubConnectionTarget {
    /// Whether the credential really carries runner-management rights here.
    pub can_manage_runners: bool,

    /// The App installation id backing this target. Always set for a
    /// `github_app` connection (and always the one the connection is pinned
    /// to); always `null` for a `pat` connection, which has no installation.
    pub installation_id: Option<i64>,

    pub kind: GithubConnectionTargetKind,

    /// Organization or user login, e.g. `nudibranches-tech`. Validated against
    /// the GitHub login character set before being echoed.
    pub login: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl GithubConnectionTarget {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        can_manage_runners: bool,
        kind: impl Into<GithubConnectionTargetKind>,
        login: impl Into<String>,
    ) -> Self {
        Self {
            can_manage_runners,
            installation_id: None,
            kind: kind.into(),
            login: login.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for GithubConnectionTarget {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("can_manage_runners")?;
        let field_1 = fields.optional("installation_id")?;
        let field_2 = fields.required("kind")?;
        let field_3 = fields.required("login")?;
        let rest = fields.rest()?;
        Ok(Self {
            can_manage_runners: field_0,
            installation_id: field_1,
            kind: field_2,
            login: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for GithubConnectionTarget {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("can_manage_runners", &self.can_manage_runners)?;
        crate::models::codec::put_some(out, "installation_id", &self.installation_id)?;
        out.put("kind", &self.kind)?;
        out.put("login", &self.login)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for GithubConnectionTarget {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for GithubConnectionTarget {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
