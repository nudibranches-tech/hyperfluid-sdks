// this file is @generated
use super::{node::Node, team::Team};

/// A node with who owns it and where it sits.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct YggNodeView {
    pub children: Vec<Node>,

    /// The owner group is gone: approve, merge, release and pin refuse.
    pub needs_owner: bool,

    /// A steward was required and its group is gone.
    pub needs_steward: bool,

    pub node: Node,

    pub owner: Option<Team>,

    /// The ancestors, the root first.
    pub path: Vec<Node>,

    pub steward: Option<Team>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl YggNodeView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        children: Vec<Node>,
        needs_owner: bool,
        needs_steward: bool,
        node: Node,
        path: Vec<Node>,
    ) -> Self {
        Self {
            children,
            needs_owner,
            needs_steward,
            node,
            owner: None,
            path,
            steward: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for YggNodeView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("children")?;
        let field_1 = fields.required("needs_owner")?;
        let field_2 = fields.required("needs_steward")?;
        let field_3 = fields.required("node")?;
        let field_4 = fields.optional("owner")?;
        let field_5 = fields.required("path")?;
        let field_6 = fields.optional("steward")?;
        let rest = fields.rest()?;
        Ok(Self {
            children: field_0,
            needs_owner: field_1,
            needs_steward: field_2,
            node: field_3,
            owner: field_4,
            path: field_5,
            steward: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for YggNodeView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("children", &self.children)?;
        out.put("needs_owner", &self.needs_owner)?;
        out.put("needs_steward", &self.needs_steward)?;
        out.put("node", &self.node)?;
        crate::models::codec::put_some(out, "owner", &self.owner)?;
        out.put("path", &self.path)?;
        crate::models::codec::put_some(out, "steward", &self.steward)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for YggNodeView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for YggNodeView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
