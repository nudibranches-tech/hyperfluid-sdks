// this file is @generated
use super::changelog_entry_response::ChangelogEntryResponse;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ListChangelogsResponse {
    /// Newest first.
    pub entries: Vec<ChangelogEntryResponse>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ListChangelogsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(entries: Vec<ChangelogEntryResponse>) -> Self {
        Self {
            entries,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ListChangelogsResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("entries")?;
        let rest = fields.rest()?;
        Ok(Self {
            entries: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ListChangelogsResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("entries", &self.entries)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ListChangelogsResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ListChangelogsResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
