// this file is @generated
use super::build_started::BuildStarted;

/// The Builder, or the build of the app, was started.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ProgressEventStartedVariant {
    pub started: BuildStarted,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ProgressEventStartedVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(started: BuildStarted) -> Self {
        Self {
            started,
            r#type: "started".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ProgressEventStartedVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("started")?;
        let field_1 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            started: field_0,
            r#type: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ProgressEventStartedVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("started", &self.started)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ProgressEventStartedVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ProgressEventStartedVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
