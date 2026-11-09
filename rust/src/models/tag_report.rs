// this file is @generated
use super::matching_tag::MatchingTag;

/// How a tag pattern read the repository's tags.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct TagReport {
    /// Tags the pattern does not read (at most 50).
    pub ignored: Vec<String>,

    pub ignored_count: i64,

    /// Matching tags, highest version first (at most 50).
    pub matching: Vec<MatchingTag>,

    pub matching_count: i64,

    /// The tag that would be deployed.
    pub selected: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TagReport {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        ignored: Vec<String>,
        ignored_count: i64,
        matching: Vec<MatchingTag>,
        matching_count: i64,
    ) -> Self {
        Self {
            ignored,
            ignored_count,
            matching,
            matching_count,
            selected: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for TagReport {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("ignored")?;
        let field_1 = fields.required("ignored_count")?;
        let field_2 = fields.required("matching")?;
        let field_3 = fields.required("matching_count")?;
        let field_4 = fields.optional("selected")?;
        let rest = fields.rest()?;
        Ok(Self {
            ignored: field_0,
            ignored_count: field_1,
            matching: field_2,
            matching_count: field_3,
            selected: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for TagReport {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("ignored", &self.ignored)?;
        out.put("ignored_count", &self.ignored_count)?;
        out.put("matching", &self.matching)?;
        out.put("matching_count", &self.matching_count)?;
        crate::models::codec::put_some(out, "selected", &self.selected)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for TagReport {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for TagReport {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
