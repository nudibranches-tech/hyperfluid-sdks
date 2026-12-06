// this file is @generated
use super::request_state::RequestState;

/// Your own open request for the access a check asks about.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct OpenRequestRefView {
    /// Approvals recorded so far.
    pub approvals: i32,

    pub id: uuid::Uuid,

    /// Approvals the rule asks for now.
    pub required: i32,

    pub state: RequestState,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OpenRequestRefView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        approvals: i32,
        id: uuid::Uuid,
        required: i32,
        state: impl Into<RequestState>,
    ) -> Self {
        Self {
            approvals,
            id,
            required,
            state: state.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for OpenRequestRefView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("approvals")?;
        let field_1 = fields.required("id")?;
        let field_2 = fields.required("required")?;
        let field_3 = fields.required("state")?;
        let rest = fields.rest()?;
        Ok(Self {
            approvals: field_0,
            id: field_1,
            required: field_2,
            state: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for OpenRequestRefView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("approvals", &self.approvals)?;
        out.put("id", &self.id)?;
        out.put("required", &self.required)?;
        out.put("state", &self.state)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for OpenRequestRefView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for OpenRequestRefView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
