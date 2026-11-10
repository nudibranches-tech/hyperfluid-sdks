// this file is @generated
use super::{
    image_source_error::ImageSourceError, resolved_image::ResolvedImage, tag_report::TagReport,
};

/// What the source would deploy now, or why it cannot.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PreviewImageSourceResponse {
    pub commit_author: Option<String>,

    pub commit_message: Option<String>,

    /// Container keys found in the file, for the "Container in file" picker.
    pub containers: Vec<String>,

    pub error: Option<ImageSourceError>,

    pub image: Option<ResolvedImage>,

    pub ok: bool,

    pub resolved_ref: Option<String>,

    pub revision: Option<String>,

    pub tags: Option<TagReport>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PreviewImageSourceResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(containers: Vec<String>, ok: bool) -> Self {
        Self {
            commit_author: None,
            commit_message: None,
            containers,
            error: None,
            image: None,
            ok,
            resolved_ref: None,
            revision: None,
            tags: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PreviewImageSourceResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("commit_author")?;
        let field_1 = fields.optional("commit_message")?;
        let field_2 = fields.required("containers")?;
        let field_3 = fields.optional("error")?;
        let field_4 = fields.optional("image")?;
        let field_5 = fields.required("ok")?;
        let field_6 = fields.optional("resolved_ref")?;
        let field_7 = fields.optional("revision")?;
        let field_8 = fields.optional("tags")?;
        let rest = fields.rest()?;
        Ok(Self {
            commit_author: field_0,
            commit_message: field_1,
            containers: field_2,
            error: field_3,
            image: field_4,
            ok: field_5,
            resolved_ref: field_6,
            revision: field_7,
            tags: field_8,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PreviewImageSourceResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "commit_author", &self.commit_author)?;
        crate::models::codec::put_some(out, "commit_message", &self.commit_message)?;
        out.put("containers", &self.containers)?;
        crate::models::codec::put_some(out, "error", &self.error)?;
        crate::models::codec::put_some(out, "image", &self.image)?;
        out.put("ok", &self.ok)?;
        crate::models::codec::put_some(out, "resolved_ref", &self.resolved_ref)?;
        crate::models::codec::put_some(out, "revision", &self.revision)?;
        crate::models::codec::put_some(out, "tags", &self.tags)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PreviewImageSourceResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PreviewImageSourceResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
