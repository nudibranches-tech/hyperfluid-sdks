// this file is @generated
use super::bucket_tag_input::BucketTagInput;

/// A bucket's tags. `wanted` is never substituted for `applied`: a tag the
/// spec asks for and the backend does not hold yet is shown as such.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct BucketTagsView {
    /// The tags the backend holds, as the operator last read them back, the
    /// platform's ownership tag left out. Absent: not read back yet, or the
    /// backend cannot say.
    pub applied: Option<Vec<BucketTagInput>>,

    /// Whether Hyperfluid manages the bucket's tags (the spec holds them).
    pub managed: bool,

    /// The tags the bucket's spec asks for. Absent: Hyperfluid does not
    /// manage the bucket's tags (any it holds were set outside Hyperfluid).
    pub wanted: Option<Vec<BucketTagInput>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BucketTagsView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(managed: bool) -> Self {
        Self {
            applied: None,
            managed,
            wanted: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for BucketTagsView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("applied")?;
        let field_1 = fields.required("managed")?;
        let field_2 = fields.optional("wanted")?;
        let rest = fields.rest()?;
        Ok(Self {
            applied: field_0,
            managed: field_1,
            wanted: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for BucketTagsView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "applied", &self.applied)?;
        out.put("managed", &self.managed)?;
        crate::models::codec::put_some(out, "wanted", &self.wanted)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for BucketTagsView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for BucketTagsView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
