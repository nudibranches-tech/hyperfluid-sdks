// this file is @generated

/// How long a Builder run may go on, in minutes. A field left absent takes its default when the
/// run is judged, never at save: what the platform owns must be able to change.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct RunLimits {
    /// A run fails after this long whatever it does: the hard stop of a run that never ends.
    pub ceiling_minutes: Option<i32>,

    /// A run that did nothing for this long fails: no message, tool call or token in its session
    /// or in any subagent session it started.
    pub idle_minutes: Option<i32>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RunLimits {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            ceiling_minutes: None,
            idle_minutes: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `ceiling_minutes`.
    #[must_use]
    pub fn ceiling_minutes(mut self, ceiling_minutes: impl Into<i32>) -> Self {
        self.ceiling_minutes = Some(ceiling_minutes.into());
        self
    }

    /// Sets `idle_minutes`.
    #[must_use]
    pub fn idle_minutes(mut self, idle_minutes: impl Into<i32>) -> Self {
        self.idle_minutes = Some(idle_minutes.into());
        self
    }
}

impl crate::models::codec::Decode for RunLimits {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("ceiling_minutes")?;
        let field_1 = fields.optional("idle_minutes")?;
        let rest = fields.rest()?;
        Ok(Self {
            ceiling_minutes: field_0,
            idle_minutes: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RunLimits {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "ceiling_minutes", &self.ceiling_minutes)?;
        crate::models::codec::put_some(out, "idle_minutes", &self.idle_minutes)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RunLimits {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RunLimits {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
