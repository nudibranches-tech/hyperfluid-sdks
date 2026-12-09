// this file is @generated

/// A Spec edit the Builder proposed, as the activity recorded it.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ProposedItemRef {
    /// The feature it is written in.
    pub capability: String,

    /// The item's id; absent for an add (it gets one when it is kept).
    pub id: Option<String>,

    /// `need`, `rule`, `example`, `access`…
    pub kind: String,

    /// `add`, `modify` or `remove`.
    pub op: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ProposedItemRef {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        capability: impl Into<String>,
        kind: impl Into<String>,
        op: impl Into<String>,
    ) -> Self {
        Self {
            capability: capability.into(),
            id: None,
            kind: kind.into(),
            op: op.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ProposedItemRef {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("capability")?;
        let field_1 = fields.optional("id")?;
        let field_2 = fields.required("kind")?;
        let field_3 = fields.required("op")?;
        let rest = fields.rest()?;
        Ok(Self {
            capability: field_0,
            id: field_1,
            kind: field_2,
            op: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ProposedItemRef {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("capability", &self.capability)?;
        crate::models::codec::put_some(out, "id", &self.id)?;
        out.put("kind", &self.kind)?;
        out.put("op", &self.op)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ProposedItemRef {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ProposedItemRef {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
