// this file is @generated
use super::tagged_kind_count::TaggedKindCount;

/// One tag of the organization, as the caller may read it.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct OrgTag {
    /// The part before the first `:`, when the tag reads as key:value.
    pub key: Option<String>,

    /// The same count per kind, in kind order.
    pub kinds: Vec<TaggedKindCount>,

    pub tag: String,

    /// Distinct resources the caller can read that carry it.
    pub total: i64,

    /// The part after the first `:`, when the tag reads as key:value.
    pub value: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OrgTag {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(kinds: Vec<TaggedKindCount>, tag: impl Into<String>, total: i64) -> Self {
        Self {
            key: None,
            kinds,
            tag: tag.into(),
            total,
            value: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for OrgTag {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("key")?;
        let field_1 = fields.required("kinds")?;
        let field_2 = fields.required("tag")?;
        let field_3 = fields.required("total")?;
        let field_4 = fields.optional("value")?;
        let rest = fields.rest()?;
        Ok(Self {
            key: field_0,
            kinds: field_1,
            tag: field_2,
            total: field_3,
            value: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for OrgTag {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "key", &self.key)?;
        out.put("kinds", &self.kinds)?;
        out.put("tag", &self.tag)?;
        out.put("total", &self.total)?;
        crate::models::codec::put_some(out, "value", &self.value)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for OrgTag {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for OrgTag {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
