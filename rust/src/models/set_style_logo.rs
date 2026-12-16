// this file is @generated
use super::logo_media_type::LogoMediaType;

#[derive(Clone, Debug, PartialEq)]
pub struct SetStyleLogo {
    pub data_base64: String,

    pub media_type: LogoMediaType,

    pub revision: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SetStyleLogo {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        data_base64: impl Into<String>,
        media_type: impl Into<LogoMediaType>,
        revision: i32,
    ) -> Self {
        Self {
            data_base64: data_base64.into(),
            media_type: media_type.into(),
            revision,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SetStyleLogo {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("data_base64")?;
        let field_1 = fields.required("media_type")?;
        let field_2 = fields.required("revision")?;
        let rest = fields.rest()?;
        Ok(Self {
            data_base64: field_0,
            media_type: field_1,
            revision: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SetStyleLogo {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("data_base64", &self.data_base64)?;
        out.put("media_type", &self.media_type)?;
        out.put("revision", &self.revision)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SetStyleLogo {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SetStyleLogo {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
