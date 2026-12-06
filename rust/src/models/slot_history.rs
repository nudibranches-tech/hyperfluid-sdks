// this file is @generated
use super::slot_usage::SlotUsage;

/// `GET .../sapience/budgets/slots` answer.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SlotHistory {
    pub from: chrono::DateTime<chrono::Utc>,

    /// Oldest first. Cut at 20 000 rows: `truncated` says so.
    pub slots: Vec<SlotUsage>,

    pub to: chrono::DateTime<chrono::Utc>,

    pub truncated: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SlotHistory {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        from: chrono::DateTime<chrono::Utc>,
        slots: Vec<SlotUsage>,
        to: chrono::DateTime<chrono::Utc>,
        truncated: bool,
    ) -> Self {
        Self {
            from,
            slots,
            to,
            truncated,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SlotHistory {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("from")?;
        let field_1 = fields.required("slots")?;
        let field_2 = fields.required("to")?;
        let field_3 = fields.required("truncated")?;
        let rest = fields.rest()?;
        Ok(Self {
            from: field_0,
            slots: field_1,
            to: field_2,
            truncated: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SlotHistory {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("from", &self.from)?;
        out.put("slots", &self.slots)?;
        out.put("to", &self.to)?;
        out.put("truncated", &self.truncated)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SlotHistory {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SlotHistory {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
