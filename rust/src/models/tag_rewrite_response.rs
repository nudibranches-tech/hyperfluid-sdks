// this file is @generated
use super::tagged_kind_count::TaggedKindCount;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct TagRewriteResponse {
    pub dry_run: bool,

    /// Resources carrying a tag the caller may read but not edit, left as
    /// they are, per kind. Resources the caller cannot read are never counted.
    pub skipped: Vec<TaggedKindCount>,

    /// Resources changed (or, for a dry run, that would change), per kind.
    pub updated: Vec<TaggedKindCount>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TagRewriteResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        dry_run: bool,
        skipped: Vec<TaggedKindCount>,
        updated: Vec<TaggedKindCount>,
    ) -> Self {
        Self {
            dry_run,
            skipped,
            updated,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for TagRewriteResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("dry_run")?;
        let field_1 = fields.required("skipped")?;
        let field_2 = fields.required("updated")?;
        let rest = fields.rest()?;
        Ok(Self {
            dry_run: field_0,
            skipped: field_1,
            updated: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for TagRewriteResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("dry_run", &self.dry_run)?;
        out.put("skipped", &self.skipped)?;
        out.put("updated", &self.updated)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for TagRewriteResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for TagRewriteResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
