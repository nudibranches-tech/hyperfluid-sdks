// this file is @generated

/// Typical load of a model for one hour of the week, in platform local time.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct LoadCell {
    /// 90th percentile of the same ratio: how busy the busy days get.
    pub busy_load: f64,

    /// 0..=23.
    pub hour: i32,

    /// Hourly samples behind the cell.
    pub samples: i32,

    /// Median of in-flight / capacity over the window, 0 = idle, 1 = full.
    pub typical_load: f64,

    /// 0 = Monday ... 6 = Sunday.
    pub weekday: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl LoadCell {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(busy_load: f64, hour: i32, samples: i32, typical_load: f64, weekday: i32) -> Self {
        Self {
            busy_load,
            hour,
            samples,
            typical_load,
            weekday,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for LoadCell {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("busy_load")?;
        let field_1 = fields.required("hour")?;
        let field_2 = fields.required("samples")?;
        let field_3 = fields.required("typical_load")?;
        let field_4 = fields.required("weekday")?;
        let rest = fields.rest()?;
        Ok(Self {
            busy_load: field_0,
            hour: field_1,
            samples: field_2,
            typical_load: field_3,
            weekday: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for LoadCell {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("busy_load", &self.busy_load)?;
        out.put("hour", &self.hour)?;
        out.put("samples", &self.samples)?;
        out.put("typical_load", &self.typical_load)?;
        out.put("weekday", &self.weekday)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for LoadCell {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for LoadCell {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
