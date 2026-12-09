// this file is @generated
use super::crawl_state_kind::CrawlStateKind;

/// The discover crawl of `main`'s Build.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CrawlState {
    pub at: Option<chrono::DateTime<chrono::Utc>>,

    pub build_id: Option<uuid::Uuid>,

    /// The commit of `main` the Build built.
    pub commit_sha: Option<String>,

    /// The page templates it found.
    pub pages: Option<i32>,

    /// Why it was not asked or failed: `no_capture`, `no_build`, `build_not_built`,
    /// `screens_captured`, `build_repo_outdated`, or the error in words.
    pub reason: Option<String>,

    pub state: CrawlStateKind,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CrawlState {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(state: impl Into<CrawlStateKind>) -> Self {
        Self {
            at: None,
            build_id: None,
            commit_sha: None,
            pages: None,
            reason: None,
            state: state.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CrawlState {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("at")?;
        let field_1 = fields.optional("build_id")?;
        let field_2 = fields.optional("commit_sha")?;
        let field_3 = fields.optional("pages")?;
        let field_4 = fields.optional("reason")?;
        let field_5 = fields.required("state")?;
        let rest = fields.rest()?;
        Ok(Self {
            at: field_0,
            build_id: field_1,
            commit_sha: field_2,
            pages: field_3,
            reason: field_4,
            state: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CrawlState {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "at", &self.at)?;
        crate::models::codec::put_some(out, "build_id", &self.build_id)?;
        crate::models::codec::put_some(out, "commit_sha", &self.commit_sha)?;
        crate::models::codec::put_some(out, "pages", &self.pages)?;
        crate::models::codec::put_some(out, "reason", &self.reason)?;
        out.put("state", &self.state)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CrawlState {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CrawlState {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
