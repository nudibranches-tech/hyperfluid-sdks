// this file is @generated
use super::bifrost_event_dto::BifrostEventDto;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct BifrostEventsResponse {
    pub end: i64,

    pub events: Vec<BifrostEventDto>,

    /// Opaque cursor for the next page; `None` when this was the last page.
    pub next_cursor: Option<String>,

    /// The preset read (`1h`…), or `custom` for an explicit `from`/`to`.
    pub range: String,

    pub start: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BifrostEventsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        end: i64,
        events: Vec<BifrostEventDto>,
        range: impl Into<String>,
        start: i64,
    ) -> Self {
        Self {
            end,
            events,
            next_cursor: None,
            range: range.into(),
            start,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for BifrostEventsResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("end")?;
        let field_1 = fields.required("events")?;
        let field_2 = fields.optional("next_cursor")?;
        let field_3 = fields.required("range")?;
        let field_4 = fields.required("start")?;
        let rest = fields.rest()?;
        Ok(Self {
            end: field_0,
            events: field_1,
            next_cursor: field_2,
            range: field_3,
            start: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for BifrostEventsResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("end", &self.end)?;
        out.put("events", &self.events)?;
        crate::models::codec::put_some(out, "next_cursor", &self.next_cursor)?;
        out.put("range", &self.range)?;
        out.put("start", &self.start)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for BifrostEventsResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for BifrostEventsResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
