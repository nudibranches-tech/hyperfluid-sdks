// this file is @generated
use super::object_delete_failure::ObjectDeleteFailure;

/// What a folder delete actually did. A partial delete is reported, never
/// rounded up to success.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DeletePrefixResult {
    /// Objects removed under the prefix, nested folders included.
    pub deleted: i64,

    /// Objects the store refused to delete (object lock, policy, …), at most
    /// the first 1000 of them.
    pub failed: Vec<ObjectDeleteFailure>,

    /// How many objects the store refused in total, listed or not.
    pub failed_count: i64,

    pub prefix: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DeletePrefixResult {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        deleted: i64,
        failed: Vec<ObjectDeleteFailure>,
        failed_count: i64,
        prefix: impl Into<String>,
    ) -> Self {
        Self {
            deleted,
            failed,
            failed_count,
            prefix: prefix.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DeletePrefixResult {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("deleted")?;
        let field_1 = fields.required("failed")?;
        let field_2 = fields.required("failed_count")?;
        let field_3 = fields.required("prefix")?;
        let rest = fields.rest()?;
        Ok(Self {
            deleted: field_0,
            failed: field_1,
            failed_count: field_2,
            prefix: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DeletePrefixResult {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("deleted", &self.deleted)?;
        out.put("failed", &self.failed)?;
        out.put("failed_count", &self.failed_count)?;
        out.put("prefix", &self.prefix)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DeletePrefixResult {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DeletePrefixResult {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
