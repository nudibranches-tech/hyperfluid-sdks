// this file is @generated
use super::version_facts::VersionFacts;

/// The version Production runs, as the rules compared against it.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct InUseVersion {
    pub commit_sha: String,

    pub facts: VersionFacts,

    pub release_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl InUseVersion {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(commit_sha: impl Into<String>, facts: VersionFacts, release_id: uuid::Uuid) -> Self {
        Self {
            commit_sha: commit_sha.into(),
            facts,
            release_id,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for InUseVersion {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("commit_sha")?;
        let field_1 = fields.required("facts")?;
        let field_2 = fields.required("release_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            commit_sha: field_0,
            facts: field_1,
            release_id: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for InUseVersion {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("commit_sha", &self.commit_sha)?;
        out.put("facts", &self.facts)?;
        out.put("release_id", &self.release_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for InUseVersion {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for InUseVersion {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
