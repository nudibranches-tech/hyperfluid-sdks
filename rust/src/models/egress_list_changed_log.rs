// this file is @generated
use super::egress_list_action::EgressListAction;

/// An egress list of an environment was created, edited or deleted.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct EgressListChangedLog {
    pub action: EgressListAction,

    pub harbor_id: uuid::Uuid,

    /// Items of the list after the change (0 for a deletion).
    pub items: i32,

    pub list: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl EgressListChangedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        action: impl Into<EgressListAction>,
        harbor_id: uuid::Uuid,
        items: i32,
        list: impl Into<String>,
    ) -> Self {
        Self {
            action: action.into(),
            harbor_id,
            items,
            list: list.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for EgressListChangedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("action")?;
        let field_1 = fields.required("harbor_id")?;
        let field_2 = fields.required("items")?;
        let field_3 = fields.required("list")?;
        let rest = fields.rest()?;
        Ok(Self {
            action: field_0,
            harbor_id: field_1,
            items: field_2,
            list: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for EgressListChangedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("action", &self.action)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("items", &self.items)?;
        out.put("list", &self.list)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for EgressListChangedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for EgressListChangedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
