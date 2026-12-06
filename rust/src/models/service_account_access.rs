// this file is @generated
use super::{access_line::AccessLine, person_ref::PersonRef};

/// The access of a service account (ADR-0077 cycle 2, B14).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ServiceAccountAccess {
    /// Members who can use the account's credentials or change it.
    pub can_act_as: Vec<PersonRef>,

    /// Lines in environments the reader cannot read, counted and never listed.
    pub hidden_lines: i32,

    pub lines: Vec<AccessLine>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ServiceAccountAccess {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(can_act_as: Vec<PersonRef>, hidden_lines: i32, lines: Vec<AccessLine>) -> Self {
        Self {
            can_act_as,
            hidden_lines,
            lines,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ServiceAccountAccess {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("can_act_as")?;
        let field_1 = fields.required("hidden_lines")?;
        let field_2 = fields.required("lines")?;
        let rest = fields.rest()?;
        Ok(Self {
            can_act_as: field_0,
            hidden_lines: field_1,
            lines: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ServiceAccountAccess {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("can_act_as", &self.can_act_as)?;
        out.put("hidden_lines", &self.hidden_lines)?;
        out.put("lines", &self.lines)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ServiceAccountAccess {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ServiceAccountAccess {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
