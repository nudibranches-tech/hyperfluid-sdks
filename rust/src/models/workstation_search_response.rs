// this file is @generated
use super::workstation_search_match::WorkstationSearchMatch;

/// The matches of one clone.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct WorkstationSearchResponse {
    pub matches: Vec<WorkstationSearchMatch>,

    /// The clone dir the paths are relative to.
    pub repo: String,

    /// The search ran out of time (10 s): `matches` is what it found so far.
    pub timed_out: bool,

    /// There were more matches than `limit`, or than the answer could hold.
    pub truncated: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl WorkstationSearchResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        matches: Vec<WorkstationSearchMatch>,
        repo: impl Into<String>,
        timed_out: bool,
        truncated: bool,
    ) -> Self {
        Self {
            matches,
            repo: repo.into(),
            timed_out,
            truncated,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for WorkstationSearchResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("matches")?;
        let field_1 = fields.required("repo")?;
        let field_2 = fields.required("timed_out")?;
        let field_3 = fields.required("truncated")?;
        let rest = fields.rest()?;
        Ok(Self {
            matches: field_0,
            repo: field_1,
            timed_out: field_2,
            truncated: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for WorkstationSearchResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("matches", &self.matches)?;
        out.put("repo", &self.repo)?;
        out.put("timed_out", &self.timed_out)?;
        out.put("truncated", &self.truncated)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for WorkstationSearchResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for WorkstationSearchResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
