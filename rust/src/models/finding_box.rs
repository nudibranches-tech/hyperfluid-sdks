// this file is @generated

/// Where a finding is on the render, in CSS pixels of its width.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct FindingBox {
    pub h: i32,

    pub w: i32,

    pub x: i32,

    pub y: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FindingBox {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(h: i32, w: i32, x: i32, y: i32) -> Self {
        Self {
            h,
            w,
            x,
            y,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for FindingBox {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("h")?;
        let field_1 = fields.required("w")?;
        let field_2 = fields.required("x")?;
        let field_3 = fields.required("y")?;
        let rest = fields.rest()?;
        Ok(Self {
            h: field_0,
            w: field_1,
            x: field_2,
            y: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for FindingBox {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("h", &self.h)?;
        out.put("w", &self.w)?;
        out.put("x", &self.x)?;
        out.put("y", &self.y)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for FindingBox {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for FindingBox {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
