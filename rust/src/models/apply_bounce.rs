// this file is @generated
use super::bounce_code::BounceCode;

/// An apply sent back: why, in plain words, and the head it was at.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ApplyBounce {
    pub code: BounceCode,

    pub head_sha: String,

    pub message: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ApplyBounce {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        code: impl Into<BounceCode>,
        head_sha: impl Into<String>,
        message: impl Into<String>,
    ) -> Self {
        Self {
            code: code.into(),
            head_sha: head_sha.into(),
            message: message.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ApplyBounce {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("code")?;
        let field_1 = fields.required("head_sha")?;
        let field_2 = fields.required("message")?;
        let rest = fields.rest()?;
        Ok(Self {
            code: field_0,
            head_sha: field_1,
            message: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ApplyBounce {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("code", &self.code)?;
        out.put("head_sha", &self.head_sha)?;
        out.put("message", &self.message)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ApplyBounce {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ApplyBounce {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
