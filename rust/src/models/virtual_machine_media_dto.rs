// this file is @generated

/// An ISO attached to a virtual machine as a CD-ROM (ADR-0079 D6).
#[derive(Clone, Debug, PartialEq)]
pub struct VirtualMachineMediaDto {
    /// Object key of the ISO in that source.
    pub image_key: String,

    /// The image source the ISO is read from; absent means `default`.
    pub image_source_ref: Option<String>,

    /// Name of the entry, unique on the virtual machine; the boot-order entry
    /// is `media:<name>`.
    pub name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl VirtualMachineMediaDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(image_key: impl Into<String>, name: impl Into<String>) -> Self {
        Self {
            image_key: image_key.into(),
            image_source_ref: None,
            name: name.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `image_source_ref`.
    #[must_use]
    pub fn image_source_ref(mut self, image_source_ref: impl Into<String>) -> Self {
        self.image_source_ref = Some(image_source_ref.into());
        self
    }
}

impl crate::models::codec::Decode for VirtualMachineMediaDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("image_key")?;
        let field_1 = fields.optional("image_source_ref")?;
        let field_2 = fields.required("name")?;
        let rest = fields.rest()?;
        Ok(Self {
            image_key: field_0,
            image_source_ref: field_1,
            name: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for VirtualMachineMediaDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("image_key", &self.image_key)?;
        crate::models::codec::put_some(out, "image_source_ref", &self.image_source_ref)?;
        out.put("name", &self.name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for VirtualMachineMediaDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for VirtualMachineMediaDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
