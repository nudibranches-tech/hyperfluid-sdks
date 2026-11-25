// this file is @generated
use super::{mirror_image_body::MirrorImageBody, mirror_run_response::MirrorRunResponse};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct MirrorStateResponse {
    pub images: Vec<MirrorImageBody>,

    pub last_run: Option<MirrorRunResponse>,

    pub schedule: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl MirrorStateResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(images: Vec<MirrorImageBody>) -> Self {
        Self {
            images,
            last_run: None,
            schedule: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for MirrorStateResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("images")?;
        let field_1 = fields.optional("last_run")?;
        let field_2 = fields.optional("schedule")?;
        let rest = fields.rest()?;
        Ok(Self {
            images: field_0,
            last_run: field_1,
            schedule: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for MirrorStateResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("images", &self.images)?;
        crate::models::codec::put_some(out, "last_run", &self.last_run)?;
        crate::models::codec::put_some(out, "schedule", &self.schedule)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for MirrorStateResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for MirrorStateResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
