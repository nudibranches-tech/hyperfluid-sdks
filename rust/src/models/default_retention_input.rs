// this file is @generated
use super::object_lock_mode_input::ObjectLockModeInput;

/// A bucket's default retention: a mode and exactly one of `days` (1 to
/// 3650) or `years` (1 to 10).
#[derive(Clone, Debug, PartialEq)]
pub struct DefaultRetentionInput {
    pub days: Option<i32>,

    pub mode: ObjectLockModeInput,

    pub years: Option<i32>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DefaultRetentionInput {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(mode: impl Into<ObjectLockModeInput>) -> Self {
        Self {
            days: None,
            mode: mode.into(),
            years: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `days`.
    #[must_use]
    pub fn days(mut self, days: impl Into<i32>) -> Self {
        self.days = Some(days.into());
        self
    }

    /// Sets `years`.
    #[must_use]
    pub fn years(mut self, years: impl Into<i32>) -> Self {
        self.years = Some(years.into());
        self
    }
}

impl crate::models::codec::Decode for DefaultRetentionInput {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("days")?;
        let field_1 = fields.required("mode")?;
        let field_2 = fields.optional("years")?;
        let rest = fields.rest()?;
        Ok(Self {
            days: field_0,
            mode: field_1,
            years: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DefaultRetentionInput {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "days", &self.days)?;
        out.put("mode", &self.mode)?;
        crate::models::codec::put_some(out, "years", &self.years)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DefaultRetentionInput {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DefaultRetentionInput {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
