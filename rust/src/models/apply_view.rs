// this file is @generated
use super::{apply_bounce::ApplyBounce, apply_state::ApplyState};

/// An apply as the Change shows it ("Applying", "Sent back").
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ApplyView {
    pub bounce: Option<ApplyBounce>,

    pub finished_at: Option<chrono::DateTime<chrono::Utc>>,

    pub requested_at: chrono::DateTime<chrono::Utc>,

    pub requested_by: uuid::Uuid,

    /// Ship (any preset): the apply goes on to Staging, the sign-off and Production.
    pub ship: bool,

    pub state: ApplyState,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ApplyView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        requested_at: chrono::DateTime<chrono::Utc>,
        requested_by: uuid::Uuid,
        ship: bool,
        state: impl Into<ApplyState>,
    ) -> Self {
        Self {
            bounce: None,
            finished_at: None,
            requested_at,
            requested_by,
            ship,
            state: state.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ApplyView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("bounce")?;
        let field_1 = fields.optional("finished_at")?;
        let field_2 = fields.required("requested_at")?;
        let field_3 = fields.required("requested_by")?;
        let field_4 = fields.required("ship")?;
        let field_5 = fields.required("state")?;
        let rest = fields.rest()?;
        Ok(Self {
            bounce: field_0,
            finished_at: field_1,
            requested_at: field_2,
            requested_by: field_3,
            ship: field_4,
            state: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ApplyView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "bounce", &self.bounce)?;
        crate::models::codec::put_some(out, "finished_at", &self.finished_at)?;
        out.put("requested_at", &self.requested_at)?;
        out.put("requested_by", &self.requested_by)?;
        out.put("ship", &self.ship)?;
        out.put("state", &self.state)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ApplyView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ApplyView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
