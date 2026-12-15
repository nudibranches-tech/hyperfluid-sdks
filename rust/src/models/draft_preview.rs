// this file is @generated

/// The live draft of a Change (owner decision 2026-11-30): the app the Builder runs in its Code
/// session while it works, framed through the session's preview
/// (`POST …/code/sessions/{id}/preview-authorize/{port}`, which only the session's owner, the
/// person who started the run, may open). Labelled a draft: only Staging and Production run images
/// the platform built.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DraftPreview {
    /// The caller's Builder session of the Change: the Code session of their active run.
    pub code_session_id: uuid::Uuid,

    /// The port of the product's entry part (`yggdrasil.yaml`, the first `web` part): where the
    /// Builder keeps the app running.
    pub port: i32,

    /// The session's sandbox runs: the port can be asked whether it listens yet.
    pub ready: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DraftPreview {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(code_session_id: uuid::Uuid, port: i32, ready: bool) -> Self {
        Self {
            code_session_id,
            port,
            ready,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DraftPreview {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("code_session_id")?;
        let field_1 = fields.required("port")?;
        let field_2 = fields.required("ready")?;
        let rest = fields.rest()?;
        Ok(Self {
            code_session_id: field_0,
            port: field_1,
            ready: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DraftPreview {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("code_session_id", &self.code_session_id)?;
        out.put("port", &self.port)?;
        out.put("ready", &self.ready)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DraftPreview {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DraftPreview {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
