// this file is @generated
use super::activity_event::ActivityEvent;

/// What `GET products/{id}/events` returns.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ProductActivity {
    /// The newest first.
    pub events: Vec<ActivityEvent>,

    /// Older Change events exist than the 500 read.
    pub truncated: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ProductActivity {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(events: Vec<ActivityEvent>, truncated: bool) -> Self {
        Self {
            events,
            truncated,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ProductActivity {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("events")?;
        let field_1 = fields.required("truncated")?;
        let rest = fields.rest()?;
        Ok(Self {
            events: field_0,
            truncated: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ProductActivity {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("events", &self.events)?;
        out.put("truncated", &self.truncated)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ProductActivity {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ProductActivity {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
