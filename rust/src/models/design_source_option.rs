// this file is @generated
use super::{deployment_place::DeploymentPlace, release_ref::ReleaseRef};

/// One entry of the version bar: a release with where it runs, or the head of `main`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DesignSourceOption {
    pub places: Vec<DeploymentPlace>,

    pub release: Option<ReleaseRef>,

    pub version: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DesignSourceOption {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(places: Vec<DeploymentPlace>, version: i32) -> Self {
        Self {
            places,
            release: None,
            version,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DesignSourceOption {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("places")?;
        let field_1 = fields.optional("release")?;
        let field_2 = fields.required("version")?;
        let rest = fields.rest()?;
        Ok(Self {
            places: field_0,
            release: field_1,
            version: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DesignSourceOption {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("places", &self.places)?;
        crate::models::codec::put_some(out, "release", &self.release)?;
        out.put("version", &self.version)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DesignSourceOption {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DesignSourceOption {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
