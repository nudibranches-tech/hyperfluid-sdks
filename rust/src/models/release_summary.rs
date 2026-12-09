// this file is @generated
use super::{release_stage::ReleaseStage, release_status::ReleaseStatus};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ReleaseSummary {
    /// The commit of `main` it is made of.
    pub commit_sha: Option<String>,

    pub content_hash: Option<String>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub created_by: uuid::Uuid,

    pub id: uuid::Uuid,

    /// `N`, cut when the release is made.
    pub number: Option<i32>,

    /// `N.k`: a patch on release N (S4); 0 for a release.
    pub patch: i32,

    pub spec_version: i32,

    pub stage: ReleaseStage,

    pub status: ReleaseStatus,

    /// The release that replaced it before it reached Production.
    pub superseded_by: Option<uuid::Uuid>,

    /// The forge tag on that commit, `<slug>/r<N>`, once it is built.
    pub tag: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ReleaseSummary {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        created_by: uuid::Uuid,
        id: uuid::Uuid,
        patch: i32,
        spec_version: i32,
        stage: impl Into<ReleaseStage>,
        status: impl Into<ReleaseStatus>,
    ) -> Self {
        Self {
            commit_sha: None,
            content_hash: None,
            created_at,
            created_by,
            id,
            number: None,
            patch,
            spec_version,
            stage: stage.into(),
            status: status.into(),
            superseded_by: None,
            tag: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ReleaseSummary {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("commit_sha")?;
        let field_1 = fields.optional("content_hash")?;
        let field_2 = fields.required("created_at")?;
        let field_3 = fields.required("created_by")?;
        let field_4 = fields.required("id")?;
        let field_5 = fields.optional("number")?;
        let field_6 = fields.required("patch")?;
        let field_7 = fields.required("spec_version")?;
        let field_8 = fields.required("stage")?;
        let field_9 = fields.required("status")?;
        let field_10 = fields.optional("superseded_by")?;
        let field_11 = fields.optional("tag")?;
        let rest = fields.rest()?;
        Ok(Self {
            commit_sha: field_0,
            content_hash: field_1,
            created_at: field_2,
            created_by: field_3,
            id: field_4,
            number: field_5,
            patch: field_6,
            spec_version: field_7,
            stage: field_8,
            status: field_9,
            superseded_by: field_10,
            tag: field_11,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ReleaseSummary {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "commit_sha", &self.commit_sha)?;
        crate::models::codec::put_some(out, "content_hash", &self.content_hash)?;
        out.put("created_at", &self.created_at)?;
        out.put("created_by", &self.created_by)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "number", &self.number)?;
        out.put("patch", &self.patch)?;
        out.put("spec_version", &self.spec_version)?;
        out.put("stage", &self.stage)?;
        out.put("status", &self.status)?;
        crate::models::codec::put_some(out, "superseded_by", &self.superseded_by)?;
        crate::models::codec::put_some(out, "tag", &self.tag)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ReleaseSummary {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ReleaseSummary {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
