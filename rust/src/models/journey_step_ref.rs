// this file is @generated

/// The step of a Journey that goes through a Screen ("J-1 · step 2").
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct JourneyStepRef {
    pub journey: String,

    /// From 1.
    pub step: i32,

    pub title: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl JourneyStepRef {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(journey: impl Into<String>, step: i32, title: impl Into<String>) -> Self {
        Self {
            journey: journey.into(),
            step,
            title: title.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for JourneyStepRef {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("journey")?;
        let field_1 = fields.required("step")?;
        let field_2 = fields.required("title")?;
        let rest = fields.rest()?;
        Ok(Self {
            journey: field_0,
            step: field_1,
            title: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for JourneyStepRef {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("journey", &self.journey)?;
        out.put("step", &self.step)?;
        out.put("title", &self.title)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for JourneyStepRef {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for JourneyStepRef {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
