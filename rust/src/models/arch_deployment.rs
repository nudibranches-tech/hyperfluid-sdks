// this file is @generated
use super::{change_ref::ChangeRef, deployment_place::DeploymentPlace, release_ref::ReleaseRef};

/// Where the product runs now: a Change's Preview, Staging, Production.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ArchDeployment {
    pub by: Option<uuid::Uuid>,

    pub change: Option<ChangeRef>,

    /// Staging and Production: the image digest of every part of the pinned release, by part.
    pub digests: Option<std::collections::HashMap<String, String>>,

    /// The entry part's image digest.
    pub image_digest: Option<String>,

    pub place: DeploymentPlace,

    /// A Preview still being deployed is not ready.
    pub ready: bool,

    pub release: Option<ReleaseRef>,

    pub since: Option<chrono::DateTime<chrono::Utc>>,

    pub url: Option<String>,

    pub volume_size: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ArchDeployment {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(place: impl Into<DeploymentPlace>, ready: bool) -> Self {
        Self {
            by: None,
            change: None,
            digests: None,
            image_digest: None,
            place: place.into(),
            ready,
            release: None,
            since: None,
            url: None,
            volume_size: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ArchDeployment {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("by")?;
        let field_1 = fields.optional("change")?;
        let field_2 = fields.optional("digests")?;
        let field_3 = fields.optional("image_digest")?;
        let field_4 = fields.required("place")?;
        let field_5 = fields.required("ready")?;
        let field_6 = fields.optional("release")?;
        let field_7 = fields.optional("since")?;
        let field_8 = fields.optional("url")?;
        let field_9 = fields.optional("volume_size")?;
        let rest = fields.rest()?;
        Ok(Self {
            by: field_0,
            change: field_1,
            digests: field_2,
            image_digest: field_3,
            place: field_4,
            ready: field_5,
            release: field_6,
            since: field_7,
            url: field_8,
            volume_size: field_9,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ArchDeployment {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "by", &self.by)?;
        crate::models::codec::put_some(out, "change", &self.change)?;
        crate::models::codec::put_some(out, "digests", &self.digests)?;
        crate::models::codec::put_some(out, "image_digest", &self.image_digest)?;
        out.put("place", &self.place)?;
        out.put("ready", &self.ready)?;
        crate::models::codec::put_some(out, "release", &self.release)?;
        crate::models::codec::put_some(out, "since", &self.since)?;
        crate::models::codec::put_some(out, "url", &self.url)?;
        crate::models::codec::put_some(out, "volume_size", &self.volume_size)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ArchDeployment {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ArchDeployment {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
