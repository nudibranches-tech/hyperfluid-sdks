// this file is @generated
use super::git_image_source::GitImageSource;

/// Where a `ContainerApp`'s main image comes from when it is not set literally
/// in `spec.image`.
#[derive(Clone, Debug, PartialEq)]
pub struct ImageSource {
    pub git: GitImageSource,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ImageSource {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(git: GitImageSource) -> Self {
        Self {
            git,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ImageSource {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("git")?;
        let rest = fields.rest()?;
        Ok(Self {
            git: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ImageSource {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("git", &self.git)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ImageSource {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ImageSource {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
