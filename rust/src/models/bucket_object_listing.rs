// this file is @generated
use super::bucket_object::BucketObject;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct BucketObjectListing {
    /// Folder-like prefixes returned when listing with `delimiter=/`.
    pub common_prefixes: Vec<String>,

    pub continuation_token: Option<String>,

    pub is_truncated: bool,

    pub objects: Vec<BucketObject>,

    pub prefix: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BucketObjectListing {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        common_prefixes: Vec<String>,
        is_truncated: bool,
        objects: Vec<BucketObject>,
        prefix: impl Into<String>,
    ) -> Self {
        Self {
            common_prefixes,
            continuation_token: None,
            is_truncated,
            objects,
            prefix: prefix.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for BucketObjectListing {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("common_prefixes")?;
        let field_1 = fields.optional("continuation_token")?;
        let field_2 = fields.required("is_truncated")?;
        let field_3 = fields.required("objects")?;
        let field_4 = fields.required("prefix")?;
        let rest = fields.rest()?;
        Ok(Self {
            common_prefixes: field_0,
            continuation_token: field_1,
            is_truncated: field_2,
            objects: field_3,
            prefix: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for BucketObjectListing {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("common_prefixes", &self.common_prefixes)?;
        crate::models::codec::put_some(out, "continuation_token", &self.continuation_token)?;
        out.put("is_truncated", &self.is_truncated)?;
        out.put("objects", &self.objects)?;
        out.put("prefix", &self.prefix)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for BucketObjectListing {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for BucketObjectListing {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
