// this file is @generated

/// One version of an object, or the delete marker a delete left in its place.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct BucketObjectVersion {
    pub etag: Option<String>,

    pub is_delete_marker: bool,

    /// Whether this is what a plain read of the key answers. A latest delete
    /// marker means the key reads as deleted.
    pub is_latest: bool,

    pub key: String,

    pub last_modified: String,

    /// Absent on a delete marker.
    pub size: Option<i64>,

    /// `null` names the version written before versioning was enabled.
    pub version_id: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BucketObjectVersion {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        is_delete_marker: bool,
        is_latest: bool,
        key: impl Into<String>,
        last_modified: impl Into<String>,
        version_id: impl Into<String>,
    ) -> Self {
        Self {
            etag: None,
            is_delete_marker,
            is_latest,
            key: key.into(),
            last_modified: last_modified.into(),
            size: None,
            version_id: version_id.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for BucketObjectVersion {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("etag")?;
        let field_1 = fields.required("is_delete_marker")?;
        let field_2 = fields.required("is_latest")?;
        let field_3 = fields.required("key")?;
        let field_4 = fields.required("last_modified")?;
        let field_5 = fields.optional("size")?;
        let field_6 = fields.required("version_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            etag: field_0,
            is_delete_marker: field_1,
            is_latest: field_2,
            key: field_3,
            last_modified: field_4,
            size: field_5,
            version_id: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for BucketObjectVersion {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "etag", &self.etag)?;
        out.put("is_delete_marker", &self.is_delete_marker)?;
        out.put("is_latest", &self.is_latest)?;
        out.put("key", &self.key)?;
        out.put("last_modified", &self.last_modified)?;
        crate::models::codec::put_some(out, "size", &self.size)?;
        out.put("version_id", &self.version_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for BucketObjectVersion {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for BucketObjectVersion {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
