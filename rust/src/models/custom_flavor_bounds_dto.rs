// this file is @generated

/// The envelope a `custom` flavor must fit in, as quantity strings.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CustomFlavorBoundsDto {
    pub cpu_max: String,

    pub cpu_min: String,

    pub disk_max: String,

    pub disk_min: String,

    pub memory_max: String,

    pub memory_min: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CustomFlavorBoundsDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        cpu_max: impl Into<String>,
        cpu_min: impl Into<String>,
        disk_max: impl Into<String>,
        disk_min: impl Into<String>,
        memory_max: impl Into<String>,
        memory_min: impl Into<String>,
    ) -> Self {
        Self {
            cpu_max: cpu_max.into(),
            cpu_min: cpu_min.into(),
            disk_max: disk_max.into(),
            disk_min: disk_min.into(),
            memory_max: memory_max.into(),
            memory_min: memory_min.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CustomFlavorBoundsDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("cpu_max")?;
        let field_1 = fields.required("cpu_min")?;
        let field_2 = fields.required("disk_max")?;
        let field_3 = fields.required("disk_min")?;
        let field_4 = fields.required("memory_max")?;
        let field_5 = fields.required("memory_min")?;
        let rest = fields.rest()?;
        Ok(Self {
            cpu_max: field_0,
            cpu_min: field_1,
            disk_max: field_2,
            disk_min: field_3,
            memory_max: field_4,
            memory_min: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CustomFlavorBoundsDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("cpu_max", &self.cpu_max)?;
        out.put("cpu_min", &self.cpu_min)?;
        out.put("disk_max", &self.disk_max)?;
        out.put("disk_min", &self.disk_min)?;
        out.put("memory_max", &self.memory_max)?;
        out.put("memory_min", &self.memory_min)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CustomFlavorBoundsDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CustomFlavorBoundsDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
