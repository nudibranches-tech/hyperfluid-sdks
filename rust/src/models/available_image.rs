// this file is @generated
use super::resolved_image::ResolvedImage;

/// A changed entry a check found and did not roll out, because the source
/// syncs manually or the organization turned automatic sync off.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AvailableImage {
    pub commit_author: Option<String>,

    pub commit_message: Option<String>,

    /// sha256 of the entry, as in `entryHash`.
    pub entry_hash: String,

    /// First check that found this entry (RFC 3339).
    pub found_at: String,

    pub image: ResolvedImage,

    /// Branch name, or the tag the pattern selected.
    pub resolved_ref: String,

    /// Commit the entry was read at.
    pub revision: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AvailableImage {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        entry_hash: impl Into<String>,
        found_at: impl Into<String>,
        image: ResolvedImage,
        resolved_ref: impl Into<String>,
        revision: impl Into<String>,
    ) -> Self {
        Self {
            commit_author: None,
            commit_message: None,
            entry_hash: entry_hash.into(),
            found_at: found_at.into(),
            image,
            resolved_ref: resolved_ref.into(),
            revision: revision.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AvailableImage {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("commitAuthor")?;
        let field_1 = fields.optional("commitMessage")?;
        let field_2 = fields.required("entryHash")?;
        let field_3 = fields.required("foundAt")?;
        let field_4 = fields.required("image")?;
        let field_5 = fields.required("resolvedRef")?;
        let field_6 = fields.required("revision")?;
        let rest = fields.rest()?;
        Ok(Self {
            commit_author: field_0,
            commit_message: field_1,
            entry_hash: field_2,
            found_at: field_3,
            image: field_4,
            resolved_ref: field_5,
            revision: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AvailableImage {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "commitAuthor", &self.commit_author)?;
        crate::models::codec::put_some(out, "commitMessage", &self.commit_message)?;
        out.put("entryHash", &self.entry_hash)?;
        out.put("foundAt", &self.found_at)?;
        out.put("image", &self.image)?;
        out.put("resolvedRef", &self.resolved_ref)?;
        out.put("revision", &self.revision)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AvailableImage {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AvailableImage {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
