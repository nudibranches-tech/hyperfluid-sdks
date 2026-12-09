// this file is @generated

/// One thing an invariant found.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct InvariantFinding {
    pub message: String,

    /// The node path it concerns.
    pub node: String,

    /// Item keys it is about.
    pub refs: Vec<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl InvariantFinding {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(message: impl Into<String>, node: impl Into<String>, refs: Vec<String>) -> Self {
        Self {
            message: message.into(),
            node: node.into(),
            refs,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for InvariantFinding {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("message")?;
        let field_1 = fields.required("node")?;
        let field_2 = fields.required("refs")?;
        let rest = fields.rest()?;
        Ok(Self {
            message: field_0,
            node: field_1,
            refs: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for InvariantFinding {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("message", &self.message)?;
        out.put("node", &self.node)?;
        out.put("refs", &self.refs)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for InvariantFinding {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for InvariantFinding {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
