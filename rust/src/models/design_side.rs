// this file is @generated
use super::{capture_summary::CaptureSummary, design_build::DesignBuild};

/// One side of Change › Design: the commit and its Build's capture.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DesignSide {
    pub build: Option<DesignBuild>,

    pub capture: Option<CaptureSummary>,

    pub commit_sha: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DesignSide {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(commit_sha: impl Into<String>) -> Self {
        Self {
            build: None,
            capture: None,
            commit_sha: commit_sha.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DesignSide {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("build")?;
        let field_1 = fields.optional("capture")?;
        let field_2 = fields.required("commit_sha")?;
        let rest = fields.rest()?;
        Ok(Self {
            build: field_0,
            capture: field_1,
            commit_sha: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DesignSide {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "build", &self.build)?;
        crate::models::codec::put_some(out, "capture", &self.capture)?;
        out.put("commit_sha", &self.commit_sha)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DesignSide {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DesignSide {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
