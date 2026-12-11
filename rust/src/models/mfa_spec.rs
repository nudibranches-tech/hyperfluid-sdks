// this file is @generated
use super::mfa_mode::MfaMode;

#[derive(Clone, Debug, Default, PartialEq)]
pub struct MfaSpec {
    pub mode: Option<MfaMode>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl MfaSpec {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            mode: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `mode`.
    #[must_use]
    pub fn mode(mut self, mode: impl Into<MfaMode>) -> Self {
        self.mode = Some(mode.into());
        self
    }
}

impl crate::models::codec::Decode for MfaSpec {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("mode")?;
        let rest = fields.rest()?;
        Ok(Self {
            mode: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for MfaSpec {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "mode", &self.mode)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for MfaSpec {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for MfaSpec {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
