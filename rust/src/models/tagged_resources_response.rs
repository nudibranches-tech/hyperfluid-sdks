// this file is @generated
use super::tagged_resource::TaggedResource;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct TaggedResourcesResponse {
    /// The resources, ordered by kind, then id. Fewer than
    /// `per_page`, or none, does not mean the end: `next_cursor` does.
    pub items: Vec<TaggedResource>,

    /// Pass it back as `cursor`, with the same tags and kinds, for what
    /// follows. `null` when nothing does. When present, keep going, even
    /// after an empty page: only a part of the matches was examined.
    pub next_cursor: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TaggedResourcesResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(items: Vec<TaggedResource>) -> Self {
        Self {
            items,
            next_cursor: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for TaggedResourcesResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("items")?;
        let field_1 = fields.optional("next_cursor")?;
        let rest = fields.rest()?;
        Ok(Self {
            items: field_0,
            next_cursor: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for TaggedResourcesResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("items", &self.items)?;
        crate::models::codec::put_some(out, "next_cursor", &self.next_cursor)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for TaggedResourcesResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for TaggedResourcesResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
