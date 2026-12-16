// this file is @generated
use super::logo_media_type::LogoMediaType;

/// A logo as the console shows it: never the raw bytes, a `data:` URL built by the server.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct StyleLogoView {
    pub bytes: i32,

    pub data_url: String,

    pub media_type: LogoMediaType,

    pub sha256: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl StyleLogoView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        bytes: i32,
        data_url: impl Into<String>,
        media_type: impl Into<LogoMediaType>,
        sha256: impl Into<String>,
    ) -> Self {
        Self {
            bytes,
            data_url: data_url.into(),
            media_type: media_type.into(),
            sha256: sha256.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for StyleLogoView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("bytes")?;
        let field_1 = fields.required("data_url")?;
        let field_2 = fields.required("media_type")?;
        let field_3 = fields.required("sha256")?;
        let rest = fields.rest()?;
        Ok(Self {
            bytes: field_0,
            data_url: field_1,
            media_type: field_2,
            sha256: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for StyleLogoView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("bytes", &self.bytes)?;
        out.put("data_url", &self.data_url)?;
        out.put("media_type", &self.media_type)?;
        out.put("sha256", &self.sha256)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for StyleLogoView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for StyleLogoView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
