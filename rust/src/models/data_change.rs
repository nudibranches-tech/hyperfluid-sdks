// this file is @generated
use super::data_op::DataOp;

/// A change to the data a node stores.
#[derive(Clone, Debug, PartialEq)]
pub struct DataChange {
    pub entity: String,

    pub field: Option<String>,

    pub node: String,

    pub op: DataOp,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DataChange {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(entity: impl Into<String>, node: impl Into<String>, op: impl Into<DataOp>) -> Self {
        Self {
            entity: entity.into(),
            field: None,
            node: node.into(),
            op: op.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `field`.
    #[must_use]
    pub fn field(mut self, field: impl Into<String>) -> Self {
        self.field = Some(field.into());
        self
    }
}

impl crate::models::codec::Decode for DataChange {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("entity")?;
        let field_1 = fields.optional("field")?;
        let field_2 = fields.required("node")?;
        let field_3 = fields.required("op")?;
        let rest = fields.rest()?;
        Ok(Self {
            entity: field_0,
            field: field_1,
            node: field_2,
            op: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DataChange {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("entity", &self.entity)?;
        crate::models::codec::put_some(out, "field", &self.field)?;
        out.put("node", &self.node)?;
        out.put("op", &self.op)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DataChange {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DataChange {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
