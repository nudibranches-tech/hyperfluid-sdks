// this file is @generated

/// "Expire current versions" (after `days`, or on `date` at midnight UTC),
/// or "remove expired delete markers": one of them per rule.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct LifecycleExpirationInput {
    /// RFC 3339, midnight UTC.
    pub date: Option<String>,

    pub days: Option<i32>,

    pub expired_object_delete_marker: Option<bool>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl LifecycleExpirationInput {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            date: None,
            days: None,
            expired_object_delete_marker: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `date`.
    #[must_use]
    pub fn date(mut self, date: impl Into<String>) -> Self {
        self.date = Some(date.into());
        self
    }

    /// Sets `days`.
    #[must_use]
    pub fn days(mut self, days: impl Into<i32>) -> Self {
        self.days = Some(days.into());
        self
    }

    /// Sets `expired_object_delete_marker`.
    #[must_use]
    pub fn expired_object_delete_marker(
        mut self,
        expired_object_delete_marker: impl Into<bool>,
    ) -> Self {
        self.expired_object_delete_marker = Some(expired_object_delete_marker.into());
        self
    }
}

impl crate::models::codec::Decode for LifecycleExpirationInput {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("date")?;
        let field_1 = fields.optional("days")?;
        let field_2 = fields.optional("expired_object_delete_marker")?;
        let rest = fields.rest()?;
        Ok(Self {
            date: field_0,
            days: field_1,
            expired_object_delete_marker: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for LifecycleExpirationInput {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "date", &self.date)?;
        crate::models::codec::put_some(out, "days", &self.days)?;
        crate::models::codec::put_some(
            out,
            "expired_object_delete_marker",
            &self.expired_object_delete_marker,
        )?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for LifecycleExpirationInput {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for LifecycleExpirationInput {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
