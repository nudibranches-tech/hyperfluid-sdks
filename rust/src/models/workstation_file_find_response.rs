// this file is @generated
use super::workstation_file::WorkstationFile;

/// The files of one clone whose path matches the query.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct WorkstationFileFindResponse {
    /// Repo-relative paths, in the order git lists them (the client ranks).
    pub matches: Vec<WorkstationFile>,

    /// The clone dir the paths are relative to.
    pub repo: String,

    /// More files matched than `limit`.
    pub truncated: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl WorkstationFileFindResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(matches: Vec<WorkstationFile>, repo: impl Into<String>, truncated: bool) -> Self {
        Self {
            matches,
            repo: repo.into(),
            truncated,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for WorkstationFileFindResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("matches")?;
        let field_1 = fields.required("repo")?;
        let field_2 = fields.required("truncated")?;
        let rest = fields.rest()?;
        Ok(Self {
            matches: field_0,
            repo: field_1,
            truncated: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for WorkstationFileFindResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("matches", &self.matches)?;
        out.put("repo", &self.repo)?;
        out.put("truncated", &self.truncated)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for WorkstationFileFindResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for WorkstationFileFindResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
