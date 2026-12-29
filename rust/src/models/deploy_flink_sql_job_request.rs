// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct DeployFlinkSqlJobRequest {
    /// The new deployment's name (same rules as a deployment's).
    pub name: String,

    pub parallelism: i32,

    /// One `INSERT INTO` statement, at most 64 KiB, validated by the gateway's `EXPLAIN`.
    pub statement: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DeployFlinkSqlJobRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>, parallelism: i32, statement: impl Into<String>) -> Self {
        Self {
            name: name.into(),
            parallelism,
            statement: statement.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DeployFlinkSqlJobRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("name")?;
        let field_1 = fields.required("parallelism")?;
        let field_2 = fields.required("statement")?;
        let rest = fields.rest()?;
        Ok(Self {
            name: field_0,
            parallelism: field_1,
            statement: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DeployFlinkSqlJobRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("name", &self.name)?;
        out.put("parallelism", &self.parallelism)?;
        out.put("statement", &self.statement)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DeployFlinkSqlJobRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DeployFlinkSqlJobRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
