// this file is @generated

/// The fixed output of increment 1, scaled in the page.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct BluewarpOutput {
    pub fps: i32,

    pub height: i32,

    pub width: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BluewarpOutput {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(fps: i32, height: i32, width: i32) -> Self {
        Self {
            fps,
            height,
            width,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for BluewarpOutput {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("fps")?;
        let field_1 = fields.required("height")?;
        let field_2 = fields.required("width")?;
        let rest = fields.rest()?;
        Ok(Self {
            fps: field_0,
            height: field_1,
            width: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for BluewarpOutput {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("fps", &self.fps)?;
        out.put("height", &self.height)?;
        out.put("width", &self.width)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for BluewarpOutput {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for BluewarpOutput {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
