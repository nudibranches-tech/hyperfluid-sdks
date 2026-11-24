// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct VolumeFillDto {
    /// The filesystem's capacity in bytes, a little over the volume's size
    /// (the platform adds the file-system overhead).
    pub capacity_bytes: Option<i64>,

    /// The volume's name, as the Volumes list shows it.
    pub name: String,

    /// Bytes used on the volume's filesystem: the guest disk image's blocks,
    /// so roughly what the guest has written (space it frees inside is only
    /// returned if it discards).
    pub used_bytes: Option<i64>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl VolumeFillDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>) -> Self {
        Self {
            capacity_bytes: None,
            name: name.into(),
            used_bytes: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for VolumeFillDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("capacity_bytes")?;
        let field_1 = fields.required("name")?;
        let field_2 = fields.optional("used_bytes")?;
        let rest = fields.rest()?;
        Ok(Self {
            capacity_bytes: field_0,
            name: field_1,
            used_bytes: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for VolumeFillDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "capacity_bytes", &self.capacity_bytes)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "used_bytes", &self.used_bytes)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for VolumeFillDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for VolumeFillDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
