// this file is @generated
use super::{change_kind::ChangeKind, change_status::ChangeStatus, ygg_next_action::YggNextAction};

/// A Change in a line, with its next action.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ChangeSummary {
    pub id: uuid::Uuid,

    pub kind: ChangeKind,

    pub next: YggNextAction,

    pub number: i32,

    pub status: ChangeStatus,

    pub title: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ChangeSummary {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        id: uuid::Uuid,
        kind: impl Into<ChangeKind>,
        next: YggNextAction,
        number: i32,
        status: impl Into<ChangeStatus>,
        title: impl Into<String>,
    ) -> Self {
        Self {
            id,
            kind: kind.into(),
            next,
            number,
            status: status.into(),
            title: title.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ChangeSummary {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("id")?;
        let field_1 = fields.required("kind")?;
        let field_2 = fields.required("next")?;
        let field_3 = fields.required("number")?;
        let field_4 = fields.required("status")?;
        let field_5 = fields.required("title")?;
        let rest = fields.rest()?;
        Ok(Self {
            id: field_0,
            kind: field_1,
            next: field_2,
            number: field_3,
            status: field_4,
            title: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ChangeSummary {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("id", &self.id)?;
        out.put("kind", &self.kind)?;
        out.put("next", &self.next)?;
        out.put("number", &self.number)?;
        out.put("status", &self.status)?;
        out.put("title", &self.title)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ChangeSummary {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ChangeSummary {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
