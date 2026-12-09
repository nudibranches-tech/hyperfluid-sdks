// this file is @generated
use super::{preview_power::PreviewPower, stop_cause::StopCause};

/// The state of a Preview, with its origin: since when, and who stopped it.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PreviewPowerView {
    pub power: PreviewPower,

    /// When the Preview entered this state; absent when it was not recorded.
    pub since: Option<chrono::DateTime<chrono::Utc>>,

    pub stop_cause: Option<StopCause>,

    /// The person who stopped it (`stop_cause: person`).
    pub stopped_by: Option<uuid::Uuid>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PreviewPowerView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(power: impl Into<PreviewPower>) -> Self {
        Self {
            power: power.into(),
            since: None,
            stop_cause: None,
            stopped_by: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PreviewPowerView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("power")?;
        let field_1 = fields.optional("since")?;
        let field_2 = fields.optional("stop_cause")?;
        let field_3 = fields.optional("stopped_by")?;
        let rest = fields.rest()?;
        Ok(Self {
            power: field_0,
            since: field_1,
            stop_cause: field_2,
            stopped_by: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PreviewPowerView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("power", &self.power)?;
        crate::models::codec::put_some(out, "since", &self.since)?;
        crate::models::codec::put_some(out, "stop_cause", &self.stop_cause)?;
        crate::models::codec::put_some(out, "stopped_by", &self.stopped_by)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PreviewPowerView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PreviewPowerView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
