// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct FlinkJobGraphVertex {
    /// `ok`, `low` or `high`; absent while Flink has not sampled the vertex.
    pub backpressure: Option<String>,

    pub id: String,

    pub name: String,

    pub parallelism: i64,

    pub records_in: i64,

    pub records_out: i64,

    pub status: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FlinkJobGraphVertex {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        id: impl Into<String>,
        name: impl Into<String>,
        parallelism: i64,
        records_in: i64,
        records_out: i64,
        status: impl Into<String>,
    ) -> Self {
        Self {
            backpressure: None,
            id: id.into(),
            name: name.into(),
            parallelism,
            records_in,
            records_out,
            status: status.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for FlinkJobGraphVertex {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("backpressure")?;
        let field_1 = fields.required("id")?;
        let field_2 = fields.required("name")?;
        let field_3 = fields.required("parallelism")?;
        let field_4 = fields.required("records_in")?;
        let field_5 = fields.required("records_out")?;
        let field_6 = fields.required("status")?;
        let rest = fields.rest()?;
        Ok(Self {
            backpressure: field_0,
            id: field_1,
            name: field_2,
            parallelism: field_3,
            records_in: field_4,
            records_out: field_5,
            status: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for FlinkJobGraphVertex {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "backpressure", &self.backpressure)?;
        out.put("id", &self.id)?;
        out.put("name", &self.name)?;
        out.put("parallelism", &self.parallelism)?;
        out.put("records_in", &self.records_in)?;
        out.put("records_out", &self.records_out)?;
        out.put("status", &self.status)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for FlinkJobGraphVertex {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for FlinkJobGraphVertex {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
