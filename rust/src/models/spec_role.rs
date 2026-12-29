// this file is @generated

/// A kind of person who uses the product (`u<n>`, shown U-n), and what they come to do.
#[derive(Clone, Debug, PartialEq)]
pub struct SpecRole {
    /// One to five short phrases.
    pub comes_to: Option<Vec<String>>,

    /// `desktop`, `tablet`, `phone`. When none is written, the Screen has desktop and tablet; that
    /// default is never written into the file.
    pub devices: Option<Vec<String>>,

    /// The directory group its people are in: informative until the template has sign-in.
    pub group: Option<String>,

    pub id: String,

    pub name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SpecRole {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(id: impl Into<String>, name: impl Into<String>) -> Self {
        Self {
            comes_to: None,
            devices: None,
            group: None,
            id: id.into(),
            name: name.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `comes_to`.
    #[must_use]
    pub fn comes_to(mut self, comes_to: impl Into<Vec<String>>) -> Self {
        self.comes_to = Some(comes_to.into());
        self
    }

    /// Sets `devices`.
    #[must_use]
    pub fn devices(mut self, devices: impl Into<Vec<String>>) -> Self {
        self.devices = Some(devices.into());
        self
    }

    /// Sets `group`.
    #[must_use]
    pub fn group(mut self, group: impl Into<String>) -> Self {
        self.group = Some(group.into());
        self
    }
}

impl crate::models::codec::Decode for SpecRole {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("comes_to")?;
        let field_1 = fields.optional("devices")?;
        let field_2 = fields.optional("group")?;
        let field_3 = fields.required("id")?;
        let field_4 = fields.required("name")?;
        let rest = fields.rest()?;
        Ok(Self {
            comes_to: field_0,
            devices: field_1,
            group: field_2,
            id: field_3,
            name: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SpecRole {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "comes_to", &self.comes_to)?;
        crate::models::codec::put_some(out, "devices", &self.devices)?;
        crate::models::codec::put_some(out, "group", &self.group)?;
        out.put("id", &self.id)?;
        out.put("name", &self.name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SpecRole {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SpecRole {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
