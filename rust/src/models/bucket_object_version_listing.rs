// this file is @generated
use super::bucket_object_version::BucketObjectVersion;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct BucketObjectVersionListing {
    /// Folder-like prefixes returned when listing with `delimiter=/`.
    pub common_prefixes: Vec<String>,

    pub is_truncated: bool,

    /// Pass both markers back to read the next page.
    pub next_key_marker: Option<String>,

    pub next_version_id_marker: Option<String>,

    pub prefix: String,

    /// By key, newest first within a key.
    pub versions: Vec<BucketObjectVersion>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BucketObjectVersionListing {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        common_prefixes: Vec<String>,
        is_truncated: bool,
        prefix: impl Into<String>,
        versions: Vec<BucketObjectVersion>,
    ) -> Self {
        Self {
            common_prefixes,
            is_truncated,
            next_key_marker: None,
            next_version_id_marker: None,
            prefix: prefix.into(),
            versions,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for BucketObjectVersionListing {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("common_prefixes")?;
        let field_1 = fields.required("is_truncated")?;
        let field_2 = fields.optional("next_key_marker")?;
        let field_3 = fields.optional("next_version_id_marker")?;
        let field_4 = fields.required("prefix")?;
        let field_5 = fields.required("versions")?;
        let rest = fields.rest()?;
        Ok(Self {
            common_prefixes: field_0,
            is_truncated: field_1,
            next_key_marker: field_2,
            next_version_id_marker: field_3,
            prefix: field_4,
            versions: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for BucketObjectVersionListing {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("common_prefixes", &self.common_prefixes)?;
        out.put("is_truncated", &self.is_truncated)?;
        crate::models::codec::put_some(out, "next_key_marker", &self.next_key_marker)?;
        crate::models::codec::put_some(
            out,
            "next_version_id_marker",
            &self.next_version_id_marker,
        )?;
        out.put("prefix", &self.prefix)?;
        out.put("versions", &self.versions)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for BucketObjectVersionListing {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for BucketObjectVersionListing {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
