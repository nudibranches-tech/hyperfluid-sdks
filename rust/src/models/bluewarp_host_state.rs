// this file is @generated
use super::{
    bluewarp_codec_state::BluewarpCodecState, bluewarp_session_state::BluewarpSessionState,
};

/// A Bluewarp desktop's host, from its last verified status.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct BluewarpHostState {
    pub codec: BluewarpCodecState,

    /// A status signed by the desktop's identity was verified within two
    /// polls.
    pub reachable: bool,

    pub session: BluewarpSessionState,

    pub version: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BluewarpHostState {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        codec: impl Into<BluewarpCodecState>,
        reachable: bool,
        session: impl Into<BluewarpSessionState>,
    ) -> Self {
        Self {
            codec: codec.into(),
            reachable,
            session: session.into(),
            version: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for BluewarpHostState {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("codec")?;
        let field_1 = fields.required("reachable")?;
        let field_2 = fields.required("session")?;
        let field_3 = fields.optional("version")?;
        let rest = fields.rest()?;
        Ok(Self {
            codec: field_0,
            reachable: field_1,
            session: field_2,
            version: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for BluewarpHostState {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("codec", &self.codec)?;
        out.put("reachable", &self.reachable)?;
        out.put("session", &self.session)?;
        crate::models::codec::put_some(out, "version", &self.version)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for BluewarpHostState {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for BluewarpHostState {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
