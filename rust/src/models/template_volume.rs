// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct TemplateVolume {
    /// Where the part sees it, "/data".
    pub mount: String,

    pub name: String,

    /// "1Gi".
    pub size: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TemplateVolume {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(mount: impl Into<String>, name: impl Into<String>, size: impl Into<String>) -> Self {
        Self {
            mount: mount.into(),
            name: name.into(),
            size: size.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for TemplateVolume {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("mount")?;
        let field_1 = fields.required("name")?;
        let field_2 = fields.required("size")?;
        let rest = fields.rest()?;
        Ok(Self {
            mount: field_0,
            name: field_1,
            size: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for TemplateVolume {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("mount", &self.mount)?;
        out.put("name", &self.name)?;
        out.put("size", &self.size)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for TemplateVolume {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for TemplateVolume {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
