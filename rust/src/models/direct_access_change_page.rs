// this file is @generated
use super::direct_access_change_response::DirectAccessChangeResponse;

/// One page of the direct changes, newest first.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DirectAccessChangePage {
    pub changes: Vec<DirectAccessChangeResponse>,

    pub next_cursor: Option<String>,

    /// Changes nobody acknowledged yet, over every page.
    pub unacknowledged: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DirectAccessChangePage {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(changes: Vec<DirectAccessChangeResponse>, unacknowledged: i32) -> Self {
        Self {
            changes,
            next_cursor: None,
            unacknowledged,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DirectAccessChangePage {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("changes")?;
        let field_1 = fields.optional("next_cursor")?;
        let field_2 = fields.required("unacknowledged")?;
        let rest = fields.rest()?;
        Ok(Self {
            changes: field_0,
            next_cursor: field_1,
            unacknowledged: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DirectAccessChangePage {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("changes", &self.changes)?;
        crate::models::codec::put_some(out, "next_cursor", &self.next_cursor)?;
        out.put("unacknowledged", &self.unacknowledged)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DirectAccessChangePage {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DirectAccessChangePage {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
