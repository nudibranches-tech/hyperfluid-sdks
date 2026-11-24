// this file is @generated

/// "Move current versions" to another storage class of the zone.
#[derive(Clone, Debug, PartialEq)]
pub struct LifecycleTransitionInput {
    /// RFC 3339, midnight UTC.
    pub date: Option<String>,

    pub days: Option<i32>,

    pub storage_class: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl LifecycleTransitionInput {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(storage_class: impl Into<String>) -> Self {
        Self {
            date: None,
            days: None,
            storage_class: storage_class.into(),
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
}

impl crate::models::codec::Decode for LifecycleTransitionInput {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("date")?;
        let field_1 = fields.optional("days")?;
        let field_2 = fields.required("storage_class")?;
        let rest = fields.rest()?;
        Ok(Self {
            date: field_0,
            days: field_1,
            storage_class: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for LifecycleTransitionInput {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "date", &self.date)?;
        crate::models::codec::put_some(out, "days", &self.days)?;
        out.put("storage_class", &self.storage_class)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for LifecycleTransitionInput {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for LifecycleTransitionInput {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
