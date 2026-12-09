// this file is @generated
use super::build_status::BuildStatus;

/// The Build a design is read from, as its origin chip names it.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DesignBuild {
    /// The Change it built, where its tests and log are read; none for a Build of `main`.
    pub change_id: Option<uuid::Uuid>,

    pub commit_sha: String,

    pub finished_at: Option<chrono::DateTime<chrono::Utc>>,

    pub id: uuid::Uuid,

    pub status: BuildStatus,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DesignBuild {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        commit_sha: impl Into<String>,
        id: uuid::Uuid,
        status: impl Into<BuildStatus>,
    ) -> Self {
        Self {
            change_id: None,
            commit_sha: commit_sha.into(),
            finished_at: None,
            id,
            status: status.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DesignBuild {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("change_id")?;
        let field_1 = fields.required("commit_sha")?;
        let field_2 = fields.optional("finished_at")?;
        let field_3 = fields.required("id")?;
        let field_4 = fields.required("status")?;
        let rest = fields.rest()?;
        Ok(Self {
            change_id: field_0,
            commit_sha: field_1,
            finished_at: field_2,
            id: field_3,
            status: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DesignBuild {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "change_id", &self.change_id)?;
        out.put("commit_sha", &self.commit_sha)?;
        crate::models::codec::put_some(out, "finished_at", &self.finished_at)?;
        out.put("id", &self.id)?;
        out.put("status", &self.status)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DesignBuild {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DesignBuild {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
