// this file is @generated

/// A listening port the daemon deliberately did not offer. Diagnostics for the
/// UI ("bound to 127.0.0.1 only" / "does not speak HTTP"); never previewable.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SkippedPreviewPort {
    pub port: i32,

    /// `loopback_only` | `not_http` today, free-form by contract: render an
    /// unrecognised value with a default branch rather than assuming a closed
    /// set (a pod keeps the daemon image it was created with).
    pub reason: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SkippedPreviewPort {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(port: i32, reason: impl Into<String>) -> Self {
        Self {
            port,
            reason: reason.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SkippedPreviewPort {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("port")?;
        let field_1 = fields.required("reason")?;
        let rest = fields.rest()?;
        Ok(Self {
            port: field_0,
            reason: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SkippedPreviewPort {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("port", &self.port)?;
        out.put("reason", &self.reason)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SkippedPreviewPort {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SkippedPreviewPort {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
