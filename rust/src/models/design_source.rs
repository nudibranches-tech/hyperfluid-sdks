// this file is @generated
use super::{
    deployment_place::DeploymentPlace, design_build::DesignBuild, release_ref::ReleaseRef,
};

/// What the Design tab reads: a Release (and where it runs) or a Spec version, the commit its Spec
/// is read at, and the Build its renders come from. "Build b-6555fc3 · Release 2 · Production".
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DesignSource {
    pub build: Option<DesignBuild>,

    pub commit_sha: String,

    /// Where that release runs now.
    pub places: Vec<DeploymentPlace>,

    pub release: Option<ReleaseRef>,

    /// The Spec version the Screens are read at.
    pub version: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DesignSource {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(commit_sha: impl Into<String>, places: Vec<DeploymentPlace>, version: i32) -> Self {
        Self {
            build: None,
            commit_sha: commit_sha.into(),
            places,
            release: None,
            version,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DesignSource {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("build")?;
        let field_1 = fields.required("commit_sha")?;
        let field_2 = fields.required("places")?;
        let field_3 = fields.optional("release")?;
        let field_4 = fields.required("version")?;
        let rest = fields.rest()?;
        Ok(Self {
            build: field_0,
            commit_sha: field_1,
            places: field_2,
            release: field_3,
            version: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DesignSource {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "build", &self.build)?;
        out.put("commit_sha", &self.commit_sha)?;
        out.put("places", &self.places)?;
        crate::models::codec::put_some(out, "release", &self.release)?;
        out.put("version", &self.version)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DesignSource {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DesignSource {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
