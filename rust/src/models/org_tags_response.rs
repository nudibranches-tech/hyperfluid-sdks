// this file is @generated
use super::org_tag::OrgTag;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct OrgTagsResponse {
    /// Most used first, then by tag.
    pub tags: Vec<OrgTag>,

    /// Whether more tags matched than `limit` returned.
    pub truncated: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OrgTagsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(tags: Vec<OrgTag>, truncated: bool) -> Self {
        Self {
            tags,
            truncated,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for OrgTagsResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("tags")?;
        let field_1 = fields.required("truncated")?;
        let rest = fields.rest()?;
        Ok(Self {
            tags: field_0,
            truncated: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for OrgTagsResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("tags", &self.tags)?;
        out.put("truncated", &self.truncated)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for OrgTagsResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for OrgTagsResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
