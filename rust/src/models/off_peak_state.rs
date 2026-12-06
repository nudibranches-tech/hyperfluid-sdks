// this file is @generated

/// The off-peak calendar as the organization sees it right now.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct OffPeakState {
    /// Calls that start now are off-peak.
    pub active_now: bool,

    /// When the current off-peak window ends. Absent when not off-peak or when
    /// it lasts beyond the look-ahead.
    pub current_window_end: Option<chrono::DateTime<chrono::Utc>>,

    /// The platform-wide discount on counted tokens, percent. A model can
    /// override it (see the availability answer).
    pub discount_percent: i32,

    /// A schedule exists and is switched on.
    pub enabled: bool,

    /// The next window to start after now.
    pub next_window_start: Option<chrono::DateTime<chrono::Utc>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OffPeakState {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(active_now: bool, discount_percent: i32, enabled: bool) -> Self {
        Self {
            active_now,
            current_window_end: None,
            discount_percent,
            enabled,
            next_window_start: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for OffPeakState {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("active_now")?;
        let field_1 = fields.optional("current_window_end")?;
        let field_2 = fields.required("discount_percent")?;
        let field_3 = fields.required("enabled")?;
        let field_4 = fields.optional("next_window_start")?;
        let rest = fields.rest()?;
        Ok(Self {
            active_now: field_0,
            current_window_end: field_1,
            discount_percent: field_2,
            enabled: field_3,
            next_window_start: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for OffPeakState {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("active_now", &self.active_now)?;
        crate::models::codec::put_some(out, "current_window_end", &self.current_window_end)?;
        out.put("discount_percent", &self.discount_percent)?;
        out.put("enabled", &self.enabled)?;
        crate::models::codec::put_some(out, "next_window_start", &self.next_window_start)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for OffPeakState {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for OffPeakState {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
