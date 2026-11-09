// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct SetThresholdsBody {
    pub critical_pct: i32,

    pub warning_pct: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SetThresholdsBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(critical_pct: i32, warning_pct: i32) -> Self {
        Self {
            critical_pct,
            warning_pct,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SetThresholdsBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("critical_pct")?;
        let field_1 = fields.required("warning_pct")?;
        let rest = fields.rest()?;
        Ok(Self {
            critical_pct: field_0,
            warning_pct: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SetThresholdsBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("critical_pct", &self.critical_pct)?;
        out.put("warning_pct", &self.warning_pct)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SetThresholdsBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SetThresholdsBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
