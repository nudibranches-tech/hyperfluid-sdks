// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct HelmConversionBranchPushedLog {
    pub base_branch: String,

    pub base_sha: Option<String>,

    pub branch: String,

    pub commit_sha: String,

    pub harbor_id: uuid::Uuid,

    pub remote_url: String,

    pub requester: uuid::Uuid,

    pub run_id: uuid::Uuid,

    pub write_secret_id: Option<uuid::Uuid>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl HelmConversionBranchPushedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        base_branch: impl Into<String>,
        branch: impl Into<String>,
        commit_sha: impl Into<String>,
        harbor_id: uuid::Uuid,
        remote_url: impl Into<String>,
        requester: uuid::Uuid,
        run_id: uuid::Uuid,
    ) -> Self {
        Self {
            base_branch: base_branch.into(),
            base_sha: None,
            branch: branch.into(),
            commit_sha: commit_sha.into(),
            harbor_id,
            remote_url: remote_url.into(),
            requester,
            run_id,
            write_secret_id: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for HelmConversionBranchPushedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("base_branch")?;
        let field_1 = fields.optional("base_sha")?;
        let field_2 = fields.required("branch")?;
        let field_3 = fields.required("commit_sha")?;
        let field_4 = fields.required("harbor_id")?;
        let field_5 = fields.required("remote_url")?;
        let field_6 = fields.required("requester")?;
        let field_7 = fields.required("run_id")?;
        let field_8 = fields.optional("write_secret_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            base_branch: field_0,
            base_sha: field_1,
            branch: field_2,
            commit_sha: field_3,
            harbor_id: field_4,
            remote_url: field_5,
            requester: field_6,
            run_id: field_7,
            write_secret_id: field_8,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for HelmConversionBranchPushedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("base_branch", &self.base_branch)?;
        crate::models::codec::put_some(out, "base_sha", &self.base_sha)?;
        out.put("branch", &self.branch)?;
        out.put("commit_sha", &self.commit_sha)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("remote_url", &self.remote_url)?;
        out.put("requester", &self.requester)?;
        out.put("run_id", &self.run_id)?;
        crate::models::codec::put_some(out, "write_secret_id", &self.write_secret_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for HelmConversionBranchPushedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for HelmConversionBranchPushedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
