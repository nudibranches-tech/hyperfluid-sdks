// this file is @generated

/// One previewable port. `declared` and `detected` are independent: a declared
/// port with nothing listening is still offered (the user may be about to start
/// the dev server), and a detected port nobody declared is offered too.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PreviewPort {
    /// In the workstation's `spec.preview.ports`.
    pub declared: bool,

    /// Answering HTTP inside the pod right now, per `hf-ws-daemon`. Always
    /// `false` when the daemon is unreachable — the console cannot tell "not
    /// listening" from "cannot ask".
    pub detected: bool,

    pub port: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PreviewPort {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(declared: bool, detected: bool, port: i32) -> Self {
        Self {
            declared,
            detected,
            port,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PreviewPort {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("declared")?;
        let field_1 = fields.required("detected")?;
        let field_2 = fields.required("port")?;
        let rest = fields.rest()?;
        Ok(Self {
            declared: field_0,
            detected: field_1,
            port: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PreviewPort {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("declared", &self.declared)?;
        out.put("detected", &self.detected)?;
        out.put("port", &self.port)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PreviewPort {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PreviewPort {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
