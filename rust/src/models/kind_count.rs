// this file is @generated
use super::inventory_kind::InventoryKind;

/// How many resources of one kind, in one environment, are in each state.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct KindCount {
    pub failing: i64,

    /// `null` for a kind that belongs to no environment.
    pub harbor_id: Option<uuid::Uuid>,

    pub in_progress: i64,

    pub kind: InventoryKind,

    pub running: i64,

    pub stopped: i64,

    pub unknown: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl KindCount {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        failing: i64,
        in_progress: i64,
        kind: impl Into<InventoryKind>,
        running: i64,
        stopped: i64,
        unknown: i64,
    ) -> Self {
        Self {
            failing,
            harbor_id: None,
            in_progress,
            kind: kind.into(),
            running,
            stopped,
            unknown,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for KindCount {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("failing")?;
        let field_1 = fields.optional("harbor_id")?;
        let field_2 = fields.required("in_progress")?;
        let field_3 = fields.required("kind")?;
        let field_4 = fields.required("running")?;
        let field_5 = fields.required("stopped")?;
        let field_6 = fields.required("unknown")?;
        let rest = fields.rest()?;
        Ok(Self {
            failing: field_0,
            harbor_id: field_1,
            in_progress: field_2,
            kind: field_3,
            running: field_4,
            stopped: field_5,
            unknown: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for KindCount {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("failing", &self.failing)?;
        crate::models::codec::put_some(out, "harbor_id", &self.harbor_id)?;
        out.put("in_progress", &self.in_progress)?;
        out.put("kind", &self.kind)?;
        out.put("running", &self.running)?;
        out.put("stopped", &self.stopped)?;
        out.put("unknown", &self.unknown)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for KindCount {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for KindCount {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
