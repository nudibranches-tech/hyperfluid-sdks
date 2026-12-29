// this file is @generated
use super::mcp_caller_kind::McpCallerKind;

/// Whose credential made the calls.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct McpCaller {
    /// The key's id, or the subject of the service account. Filter by it with `caller`.
    pub id: uuid::Uuid,

    pub kind: McpCallerKind,

    /// Absent once the key or the account is gone.
    pub name: Option<String>,

    /// The person the key acts for, or who made it.
    pub person: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl McpCaller {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(id: uuid::Uuid, kind: impl Into<McpCallerKind>) -> Self {
        Self {
            id,
            kind: kind.into(),
            name: None,
            person: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for McpCaller {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("id")?;
        let field_1 = fields.required("kind")?;
        let field_2 = fields.optional("name")?;
        let field_3 = fields.optional("person")?;
        let rest = fields.rest()?;
        Ok(Self {
            id: field_0,
            kind: field_1,
            name: field_2,
            person: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for McpCaller {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("id", &self.id)?;
        out.put("kind", &self.kind)?;
        crate::models::codec::put_some(out, "name", &self.name)?;
        crate::models::codec::put_some(out, "person", &self.person)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for McpCaller {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for McpCaller {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
