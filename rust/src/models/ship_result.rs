// this file is @generated
use super::{blocker::Blocker, change_view::ChangeView, next_step::NextStep};

/// `POST changes/{change_id}/ship`: how far Ship took the Change, and what stopped it.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ShipResult {
    pub change: ChangeView,

    pub reached: NextStep,

    pub stopped_by: Option<Blocker>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ShipResult {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(change: ChangeView, reached: impl Into<NextStep>) -> Self {
        Self {
            change,
            reached: reached.into(),
            stopped_by: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ShipResult {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("change")?;
        let field_1 = fields.required("reached")?;
        let field_2 = fields.optional("stopped_by")?;
        let rest = fields.rest()?;
        Ok(Self {
            change: field_0,
            reached: field_1,
            stopped_by: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ShipResult {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("change", &self.change)?;
        out.put("reached", &self.reached)?;
        crate::models::codec::put_some(out, "stopped_by", &self.stopped_by)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ShipResult {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ShipResult {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
