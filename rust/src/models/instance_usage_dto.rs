// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct InstanceUsageDto {
    pub cpu_millicores: Option<f64>,

    pub memory_mib: Option<f64>,

    pub name: String,

    /// Container restarts of this instance over the range.
    pub restarts: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl InstanceUsageDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>, restarts: i64) -> Self {
        Self {
            cpu_millicores: None,
            memory_mib: None,
            name: name.into(),
            restarts,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for InstanceUsageDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("cpu_millicores")?;
        let field_1 = fields.optional("memory_mib")?;
        let field_2 = fields.required("name")?;
        let field_3 = fields.required("restarts")?;
        let rest = fields.rest()?;
        Ok(Self {
            cpu_millicores: field_0,
            memory_mib: field_1,
            name: field_2,
            restarts: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for InstanceUsageDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "cpu_millicores", &self.cpu_millicores)?;
        crate::models::codec::put_some(out, "memory_mib", &self.memory_mib)?;
        out.put("name", &self.name)?;
        out.put("restarts", &self.restarts)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for InstanceUsageDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for InstanceUsageDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
