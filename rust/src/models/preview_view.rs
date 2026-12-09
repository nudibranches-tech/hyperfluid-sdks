// this file is @generated
use super::preview_state::PreviewState;

/// The running Preview of a Change: its own app, built from one Build, seeded with sample data.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PreviewView {
    /// The app's name: `<slug>-c<n>`.
    pub app_slug: String,

    pub build_id: Option<uuid::Uuid>,

    /// The commit the Build behind it built.
    pub commit_sha: Option<String>,

    /// What went wrong, with the app's last events, when it failed.
    pub error: Option<String>,

    pub last_build_at: chrono::DateTime<chrono::Utc>,

    pub state: PreviewState,

    pub url: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PreviewView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        app_slug: impl Into<String>,
        last_build_at: chrono::DateTime<chrono::Utc>,
        state: impl Into<PreviewState>,
    ) -> Self {
        Self {
            app_slug: app_slug.into(),
            build_id: None,
            commit_sha: None,
            error: None,
            last_build_at,
            state: state.into(),
            url: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PreviewView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("app_slug")?;
        let field_1 = fields.optional("build_id")?;
        let field_2 = fields.optional("commit_sha")?;
        let field_3 = fields.optional("error")?;
        let field_4 = fields.required("last_build_at")?;
        let field_5 = fields.required("state")?;
        let field_6 = fields.optional("url")?;
        let rest = fields.rest()?;
        Ok(Self {
            app_slug: field_0,
            build_id: field_1,
            commit_sha: field_2,
            error: field_3,
            last_build_at: field_4,
            state: field_5,
            url: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PreviewView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("app_slug", &self.app_slug)?;
        crate::models::codec::put_some(out, "build_id", &self.build_id)?;
        crate::models::codec::put_some(out, "commit_sha", &self.commit_sha)?;
        crate::models::codec::put_some(out, "error", &self.error)?;
        out.put("last_build_at", &self.last_build_at)?;
        out.put("state", &self.state)?;
        crate::models::codec::put_some(out, "url", &self.url)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PreviewView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PreviewView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
