// this file is @generated
use super::tag_response::TagResponse;

/// Tags for a repository under a project the caller may pull from.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct TagsResponse {
    /// Full repository path `<org-slug>/<project-name>/<image>`.
    pub repository: String,

    pub tags: Vec<TagResponse>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TagsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(repository: impl Into<String>, tags: Vec<TagResponse>) -> Self {
        Self {
            repository: repository.into(),
            tags,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for TagsResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("repository")?;
        let field_1 = fields.required("tags")?;
        let rest = fields.rest()?;
        Ok(Self {
            repository: field_0,
            tags: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for TagsResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("repository", &self.repository)?;
        out.put("tags", &self.tags)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for TagsResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for TagsResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
