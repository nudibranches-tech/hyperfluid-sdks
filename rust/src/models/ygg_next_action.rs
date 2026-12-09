// this file is @generated
use super::{assignee::Assignee, blocker::Blocker, next_step::NextStep};

/// The one thing a Change waits for now. `YggNextAction` in the API: the log investigation agent
/// has a `NextAction` of its own.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct YggNextAction {
    pub blocked_by: Option<Vec<Blocker>>,

    pub step: NextStep,

    /// Who must act; empty while the platform works (a Build, a Preview deploying).
    pub who: Vec<Assignee>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl YggNextAction {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(step: impl Into<NextStep>, who: Vec<Assignee>) -> Self {
        Self {
            blocked_by: None,
            step: step.into(),
            who,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for YggNextAction {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("blocked_by")?;
        let field_1 = fields.required("step")?;
        let field_2 = fields.required("who")?;
        let rest = fields.rest()?;
        Ok(Self {
            blocked_by: field_0,
            step: field_1,
            who: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for YggNextAction {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "blocked_by", &self.blocked_by)?;
        out.put("step", &self.step)?;
        out.put("who", &self.who)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for YggNextAction {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for YggNextAction {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
